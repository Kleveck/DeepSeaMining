package pt.isec.pa.deepsea.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.DeepSeaManager;

import java.lang.reflect.Method;
import java.util.List;
import java.util.prefs.Preferences;

import static org.junit.jupiter.api.Assertions.*;

public class SaveLoadHandlerTest {

    private SaveLoadHandler handler;
    private Preferences prefs;

    @BeforeEach
    void setUp() throws Exception {
        handler = new SaveLoadHandler(new DeepSeaManager());
        prefs = Preferences.userNodeForPackage(SaveLoadHandler.class);
        prefs.clear(); // limpa o que estiver guardado entre testes
    }

    @AfterEach
    void tearDown() throws Exception {
        prefs.clear();
    }

    @Test
    void testGetRecentFilesReturnsEmptyByDefault() {
        // sem nada guardado, devolve lista vazia
        List<String> recent = handler.getRecentFiles();
        assertTrue(recent.isEmpty());
    }

    @Test
    void testAddRecentAddsFile() throws Exception {
        // adiciona um ficheiro e confirma que aparece na lista
        invokeAddRecent("test1.dsm");
        List<String> recent = handler.getRecentFiles();
        assertEquals(1, recent.size());
        assertEquals("test1.dsm", recent.get(0));
    }

    @Test
    void testAddRecentMostRecentFirst() throws Exception {
        // o ultimo ficheiro adicionado fica no topo da lista
        invokeAddRecent("first.dsm");
        invokeAddRecent("second.dsm");
        invokeAddRecent("third.dsm");

        List<String> recent = handler.getRecentFiles();
        assertEquals("third.dsm", recent.get(0));
        assertEquals("second.dsm", recent.get(1));
        assertEquals("first.dsm", recent.get(2));
    }

    @Test
    void testAddRecentLimitsToMax5() throws Exception {
        // adicionar mais de 5 ficheiros. só os últimos 5 devem ficar guardados
        for (int i = 1; i <= 7; i++) {
            invokeAddRecent("file" + i + ".dsm");
        }

        List<String> recent = handler.getRecentFiles();
        assertEquals(5, recent.size());
        assertEquals("file7.dsm", recent.get(0));
        assertEquals("file3.dsm", recent.get(4));
    }

    @Test
    void testAddRecentRemovesDuplicates() throws Exception {
        // adicionar o mesmo ficheiro 2 vezes. só aparece uma vez
        invokeAddRecent("file1.dsm");
        invokeAddRecent("file2.dsm");
        invokeAddRecent("file1.dsm");

        List<String> recent = handler.getRecentFiles();
        assertEquals(2, recent.size());
        assertEquals("file1.dsm", recent.get(0));
        assertEquals("file2.dsm", recent.get(1));
    }

    //testes-----------------------
    private void invokeAddRecent(String path) throws Exception {
        Method method = SaveLoadHandler.class.getDeclaredMethod("addRecent", String.class);
        method.setAccessible(true);
        method.invoke(handler, path);
    }
}
