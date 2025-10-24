package com.projet;

import com.projet.classes.Tache;
import com.projet.service.ProjetService;
import com.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ProjetServiceTest {

    private ProjetService projetService;
    private HibernateUtil mockHibernateUtil;
    private Session mockSession;
    private Query<Tache> mockQuery;

    @BeforeEach
    void setUp() {
        mockHibernateUtil = mock(HibernateUtil.class);
        mockSession = mock(Session.class);
        mockQuery = mock(Query.class);

        projetService = new ProjetService() {
            @Override
            public Session getSession() {
                return mockSession; // Retourne la session mockée
            }
        };

        projetService.sessionFactory = mockHibernateUtil;
        when(mockHibernateUtil.getSession()).thenReturn(mockSession);
    }

    @Test
    void testGetTachesPlanifieesByProjet() {
        // Données de test
        Tache tache1 = new Tache();
        tache1.setNom("Tâche 1");
        List<Tache> taches = List.of(tache1);

        // Mock de la query Hibernate
        when(mockSession.createQuery(anyString(), eq(Tache.class))).thenReturn(mockQuery);
        when(mockQuery.getResultList()).thenReturn(taches);

        List<Tache> result = projetService.getTachesPlanifieesByProjet(1);

        // Vérifications
        verify(mockSession, times(1)).createQuery(anyString(), eq(Tache.class));
        verify(mockQuery, times(1)).getResultList();

        assertEquals(1, result.size());
        assertEquals("Tâche 1", result.get(0).getNom());
    }

    @Test
    void testGetTachesRealiseesWithDates() {
        // Données de test
        Tache tache1 = new Tache();
        tache1.setNom("Tâche 1");
        List<Tache> taches = List.of(tache1);

        // Mock de la query Hibernate
        when(mockSession.createQuery(anyString(), eq(Tache.class))).thenReturn(mockQuery);
        when(mockQuery.getResultList()).thenReturn(taches);

        List<Tache> result = projetService.getTachesRealiseesWithDates(1);

        // Vérifications
        verify(mockSession, times(1)).createQuery(anyString(), eq(Tache.class));
        verify(mockQuery, times(1)).getResultList();

        assertEquals(1, result.size());
        assertEquals("Tâche 1", result.get(0).getNom());
    }
}
