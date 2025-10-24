package com.projet;

import com.projet.classes.Employe;
import com.projet.classes.Projet;
import com.projet.classes.Tache;
import com.projet.service.EmployeService;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EmployeServiceTest {

    private EmployeService employeService;
    private Session mockSession;
    private Query<Tache> mockTacheQuery;
    private Query<Projet> mockProjetQuery;

    @BeforeEach
    void setUp() {
        employeService = new EmployeService();

        // Mock session et queries
        mockSession = mock(Session.class);
        mockTacheQuery = mock(Query.class);
        mockProjetQuery = mock(Query.class);

        // Remplacer la méthode getSession() de HibernateUtil pour retourner mockSession
        employeService = spy(employeService);
        doReturn(mockSession).when(employeService).getSession(); // ajouter getSession() dans ton service
    }

    @Test
    void testGetTachesRealiseesByEmploye() {
        Tache tache1 = new Tache();
        tache1.setNom("Tâche 1");

        when(mockSession.createQuery(anyString(), eq(Tache.class))).thenReturn(mockTacheQuery);
        when(mockTacheQuery.setParameter(anyString(), anyInt())).thenReturn(mockTacheQuery);
        when(mockTacheQuery.getResultList()).thenReturn(List.of(tache1));

        List<Tache> result = employeService.getTachesRealiseesByEmploye(1);

        verify(mockSession, times(1)).createQuery(anyString(), eq(Tache.class));
        assertEquals(1, result.size());
        assertEquals("Tâche 1", result.get(0).getNom());
    }

    @Test
    void testGetProjetsGeresParEmploye() {
        Projet projet1 = new Projet();
        projet1.setNom("Projet 1");

        when(mockSession.createQuery(anyString(), eq(Projet.class))).thenReturn(mockProjetQuery);
        when(mockProjetQuery.setParameter(anyString(), anyInt())).thenReturn(mockProjetQuery);
        when(mockProjetQuery.getResultList()).thenReturn(List.of(projet1));

        List<Projet> result = employeService.getProjetsGeresParEmploye(1);

        verify(mockSession, times(1)).createQuery(anyString(), eq(Projet.class));
        assertEquals(1, result.size());
        assertEquals("Projet 1", result.get(0).getNom());
    }
}
