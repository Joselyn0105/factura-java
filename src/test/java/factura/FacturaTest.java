package factura;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacturaTest {

    private ServicioPrecios precios;
    private Factura factura;

    @BeforeEach
    void preparar() {
        precios = mock(ServicioPrecios.class);
        when(precios.precioDe("CUADERNO")).thenReturn(2.50);
        factura = new Factura(precios);
    }

    // Ejemplo inicial
    @Test
    void subtotalMultiplicaCantidadPorPrecio() {
        factura.agregar("CUADERNO", 4);

        assertEquals(10.00, factura.subtotal(), 0.001);
    }

    // Paso 3: R5 sin descuento
    @Test
    void ivaEsQuincePorCientoSinDescuento() {
        when(precios.precioDe("MOCHILA")).thenReturn(30.00);
        factura.agregar("MOCHILA", 2);

        assertEquals(9.00, factura.iva(), 0.001);
    }

    // R1: Cantidad 0 lanza excepción
    @Test
    void agregarCantidadCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.agregar("CUADERNO", 0));
    }

    // R1: Cantidad negativa lanza excepción
    @Test
    void agregarCantidadNegativaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.agregar("CUADERNO", -2));
    }

    // R2: Suma de varios productos (4 * 2.50 + 3 * 30.00 = 100.00)
    @Test
    void subtotalSumaVariosProductos() {
        when(precios.precioDe("MOCHILA")).thenReturn(30.00);
        factura.agregar("CUADERNO", 4);
        factura.agregar("MOCHILA", 3);

        assertEquals(100.00, factura.subtotal(), 0.001);
    }

    // R3: Descuento mayor a 100 lanza excepción
    @Test
    void descuentoMayorACienLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.aplicarDescuento(101));
    }

    // R3: Descuento negativo lanza excepción
    @Test
    void descuentoNegativoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> factura.aplicarDescuento(-1));
    }

    // R4 y R6: Descuento del 10 % sobre subtotal 100 -> IVA 13.50 -> Total 103.50
    @Test
    void descuentoSeAplicaAntesDelIva() {
        when(precios.precioDe("MOCHILA")).thenReturn(30.00);
        factura.agregar("CUADERNO", 4);
        factura.agregar("MOCHILA", 3);
        factura.aplicarDescuento(10);

        assertEquals(103.50, factura.total(), 0.001);
    }

    // R4 y R6: Descuento del 100 % da total 0.00
    @Test
    void descuentoDelCienPorCientoDaTotalCero() {
        factura.agregar("CUADERNO", 4);
        factura.aplicarDescuento(100);

        assertEquals(0.00, factura.total(), 0.001);
    }

    // R6: Factura vacía da total 0.00
    @Test
    void facturaVaciaTieneTotalCero() {
        assertEquals(0.00, factura.total(), 0.001);
    }

    // R7: Consulta el precio una sola vez por producto
    @Test
    void consultaElPrecioUnaSolaVezPorProducto() {
        factura.agregar("CUADERNO", 4);

        verify(precios, times(1)).precioDe("CUADERNO");
    }
}
