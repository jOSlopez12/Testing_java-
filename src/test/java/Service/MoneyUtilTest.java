package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class MoneyUtilTest {

    @Test
    public void format_convierteCentavosAStringConDosDecimales() {
        assertEquals("0.00",  MoneyUtil.format(0));
        assertEquals("0.01",  MoneyUtil.format(1));
        assertEquals("12.34", MoneyUtil.format(1234));
        assertEquals("-0.99", MoneyUtil.format(-99));
        assertEquals("1000.00", MoneyUtil.format(100000));
    }

    @Test
    public void add_sumaCentavosManteniendoSigno() {
        assertEquals(300, MoneyUtil.add(100, 200));
        assertEquals(0,   MoneyUtil.add(100, -100));
        assertEquals(-50, MoneyUtil.add(-75, 25));
    }

    @Test
    public void percentage_calculaPorcentajeRedondeandoHalfUp() {
        // 10% de 123 = 12.3 -> 12 (porque está por debajo de .5)
        assertEquals(12, MoneyUtil.percentage(123, 10));
        // 5% de 19 = 0.95 -> 1 (redondeo .5 hacia arriba)
        assertEquals(1,  MoneyUtil.percentage(19, 5));
        // 25% de 200 = 50 exacto
        assertEquals(50, MoneyUtil.percentage(200, 25));
    }

    @Test
    public void addTax_sumaImpuestoAlSubtotal() {
        // base 1000 (10.00), IVA 12% => 1120 (11.20)
        assertEquals(1120, MoneyUtil.addTax(1000, 12));
        // base 199 (1.99), 15% => 199 + 30 = 229 (1. + 0.30 redondeado)
        assertEquals(229, MoneyUtil.addTax(199, 15));
    }
}