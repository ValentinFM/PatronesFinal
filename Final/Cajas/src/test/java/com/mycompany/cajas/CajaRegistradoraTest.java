package com.mycompany.cajas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

public class CajaRegistradoraTest {
    
    private LectorDeTarjetas lectorFalso;
    private CajaRegistradora caja;

    @BeforeEach
    public void setUp() {
        
        lectorFalso = Mockito.mock(LectorDeTarjetas.class);

        caja = new CajaRegistradora(lectorFalso);
    }

    @Test
    public void testCobrarClienteVipTieneDescuento() {
        
        when(lectorFalso.esClienteVip("999")).thenReturn(true);


        double resultado = caja.cobrar("999", 1000.0);

      
        assertEquals(800.0, resultado, 0.01);
        
        
        verify(lectorFalso, times(1)).esClienteVip("999");
    }

    @Test
    public void testCobrarClienteNormalPagaCompleto() {
     
        when(lectorFalso.esClienteVip("111")).thenReturn(false);

     
        double resultado = caja.cobrar("111", 1000.0);

        assertEquals(1000.0, resultado, 0.01);
        
     
        verify(lectorFalso, atLeastOnce()).esClienteVip("111");
    }

    @Test
    public void testCobrarMontoCeroLanzaError() {
       
        Exception error = assertThrows(IllegalArgumentException.class, () -> {
            caja.cobrar("111", 0.0);
        });

      
        assertEquals("El monto debe ser mayor a cero", error.getMessage());
        
      
        verify(lectorFalso, never()).esClienteVip(anyString());
    }
}