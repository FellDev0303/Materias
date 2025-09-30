/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author LENOVO
 */
public class GrupoMateriaTest {

    @Test
    public void testAgregarYBuscarGrupo() {
        // Creamos una materia y un grupo de esta 
        Materia materia = new Materia("MAT01", "Matemáticas", 3, null, 0);
        GrupoMateria grupo1 = new GrupoMateria(10, "Prof. Pérez", 4.5, 20, 18);

        // agregamos el grupo y lo buscamos xd
        materia.agregarGrupo(grupo1);
        String resultado = materia.buscarGrupo(10);

        //Nos aseguramos que esta busqueda de información sea correcta c: 
        assertTrue(resultado.contains("Codigo del grupo: 10"));
        assertTrue(resultado.contains("Profesor del grupo:Prof. Pérez"));
    }

    @Test
    public void testMayorPromedioDeGrupo() {
        Materia materia = new Materia("MAT02", "Física", 3, null, 0);

        GrupoMateria g1 = new GrupoMateria(1, "Prof. A", 3.5, 15, 10);
        GrupoMateria g2 = new GrupoMateria(2, "Prof. B", 4.8, 20, 18);
        GrupoMateria g3 = new GrupoMateria(3, "Prof. C", 2.9, 10, 6);

        materia.agregarGrupo(g1);
        materia.agregarGrupo(g2);
        materia.agregarGrupo(g3);

        double mayorProm = materia.mayorPromedioDeGrupo();

        assertEquals(4.8, mayorProm, 0.01);
    }

    @Test
    public void testModificarProfesor() {
        Materia materia = new Materia("MAT03", "Química", 2, null, 0);
        GrupoMateria grupo = new GrupoMateria(50, "Prof. Viejo", 3.0, 12, 8);

        materia.agregarGrupo(grupo);

        // Modificamos el profesor 
        materia.modificarProfesor(50, "Prof. Nuevo");

        // Verificamos que si se haya efectuado el cambio de profesor.
        String resultado = materia.buscarGrupo(50);
        assertTrue(resultado.contains("Profesor del grupo:Prof. Nuevo"));
    }
}
