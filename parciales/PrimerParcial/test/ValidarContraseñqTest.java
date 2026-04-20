/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import password.ValidarContraseña;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class ValidarContraseñqTest {
    
    private ValidarContraseña validator;
    
    @Before
    public void setUp() {
        validator = new ValidarContraseña();
    }
    @Test
    public void testContrasenaValida() {
        assertTrue(validator.ValidarContraseña("Password1"));
    }
    @Test
    public void testSinMayusculas() {
        assertFalse(validator.ValidarContraseña("password1"));
    }
    @Test
    public void testSinNumeros() {
        assertFalse(validator.ValidarContraseña("Password"));
    }
    @Test
    public void testMuyCorta() {
        assertFalse(validator.ValidarContraseña("pas1"));
    }
    @Test
    public void testCadenaVacia() {   
        assertFalse(validator.ValidarContraseña(""));
    }
}
