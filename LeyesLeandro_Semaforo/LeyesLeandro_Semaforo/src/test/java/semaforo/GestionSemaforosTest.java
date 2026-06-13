package semaforo;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

class GestionSemaforosTest {

    GestionSemaforosService service;
    Semaforo semaforoPorDefecto;

    @BeforeEach
    public void setUp() {
        service = new GestionSemaforosService();
        semaforoPorDefecto = service.registrarSemaforo(1, false, "Av. San Martin y Rivadavia", "Basic LED");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("Prueba finalizada correctamente.");
    }

    @Test
    public void testComposicionSemaforoLuz() {
        ArrayList<Luz> luces = semaforoPorDefecto.getLuces();

        assertEquals(3, luces.size(), "El semaforo debe componerse de exactamente 3 luces");
        Luz luzPosicion0 = luces.get(0);
        assertSame(luzPosicion0, semaforoPorDefecto.getLuces().get(0), "La luz en posicion 0 debe ser la misma instancia guardada internamente");
    }

    @Test
    @Timeout(value = 400, unit = TimeUnit.MILLISECONDS)
    public void testOrdenYaAsignada() {

        Persona persona = service.registrarPersona("Anna Ruiz", "anna@mail.com");
        Denuncia denuncia = service.generarDenuncia(persona, semaforoPorDefecto, 100, LocalDate.now(), "Bolivar", "Colon", "Luz rota", "Alta");

        OrdenComposicion primeraOrden = service.elaborarOrden(denuncia, LocalDate.now().plusDays(3), "Reparacion de luz roja");

        OrdenComposicion segundaOrden = new OrdenComposicion(99, LocalDate.now().plusDays(5), "Segunda orden", denuncia);

        assertThrows(OrdenYaAsignadaException.class, () -> { service.asignarOrden(denuncia, segundaOrden);}, "Debe lanzar OrdenYaAsignadaException al intentar asignar una segunda orden");
    }

    @Test
    public void testFlujoReparacionExitoso() {

        ArrayList<Miembro> miembros = new ArrayList<>();
        miembros.add(new Miembro(1, "Leandro Leyes", "Electricista"));
        miembros.add(new Miembro(2, "Patricio Pascual", "Tecnico"));
        miembros.add(new Miembro(3, "Azul De La Hoz", "Ayudante"));
        miembros.add(new Miembro(4, "Lionel Andres Messi", "Supervisor"));

        EquipoControl equipo = new EquipoControl(10, "Electricidad Vial", miembros);

        Persona persona = service.registrarPersona("Juan Perez", "juan@mail.com");
        Denuncia denuncia = service.generarDenuncia(persona, semaforoPorDefecto, 200, LocalDate.now(), "Mitre", "Belgrano", "Semaforo sin luz", "Media");
        OrdenComposicion orden = service.elaborarOrden(denuncia, LocalDate.now().plusDays(2), "Cambio de modulo LED");
        service.asignarEquipo(orden, equipo);

        service.registrarReparacion(orden, LocalDate.now());

        assertEquals("libre", equipo.getEstado(), "El estado del equipo debe ser 'libre' tras la reparacion");

        for (Miembro m : equipo.getMiembros()) {
            assertTrue(m.isLibre(), "El miembro " + m.getNombre() + " debe estar libre tras la reparacion");
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"Alta", "Media", "Baja"})
    public void testPrioridadValida(String prioridad) {
        Persona persona = service.registrarPersona("Test", "test@mail.com");
        Denuncia denuncia = new Denuncia(300, LocalDate.now(), "Av. Illia", "9 de Julio", "Problema de prueba", prioridad, persona, semaforoPorDefecto);

        assertTrue(denuncia.esPrioridadValida(), "La prioridad '" + prioridad + "' debe ser valida");
    }

    @Test
    public void testHistorialDenunciasSemaforo() {
        Persona persona = service.registrarPersona("Leandro Leyes", "leandro@mail.com");

        service.generarDenuncia(persona, semaforoPorDefecto, 401, LocalDate.now().minusDays(10), "Rivadavia", "San Martin", "Luz verde rota", "Alta");
        service.generarDenuncia(persona, semaforoPorDefecto, 402, LocalDate.now().minusDays(5), "Rivadavia", "San Martin", "Luz roja parpadeando", "Media");
        service.generarDenuncia(persona, semaforoPorDefecto, 403, LocalDate.now(), "Rivadavia", "San Martin", "Sin energia", "Alta");
        assertEquals(3, service.cantDenunciasSemaforo(semaforoPorDefecto), "El semaforo debe tener exactamente 3 denuncias registradas");
    }
}
