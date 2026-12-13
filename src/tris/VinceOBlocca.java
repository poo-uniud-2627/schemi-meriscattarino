// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;
/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Mossa migliore = null;
        int punteggioMigliore = 0;

        Segno mio = partita.getTurno();
        Segno avversario = mio.altro();

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {

                        if (!partita.isValida(rg, cg, r, c)) {
                            continue;
                        }

                        int punteggio = 1;

                        if (vincePiccolo(partita, rg, cg, r, c, mio)) {
                            if (vinceGrande(partita, rg, cg, mio)) {
                                punteggio = 4;
                            } else {
                                punteggio = 3;
                            }
                        } else if (vincePiccolo(partita, rg, cg, r, c, avversario)) {
                            punteggio = 2;
                        }

                        if (punteggio > punteggioMigliore) {
                            punteggioMigliore = punteggio;
                            migliore = new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        return migliore;
    }

    private boolean vincePiccolo(UltimateTris partita,
                                 int rg, int cg,
                                 int r, int c, Segno segno) {

        Griglia<Segno> copia = new Griglia<>(3, 3);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Segno s = partita.get(rg, cg, i, j);

                if (s != null) {
                    copia.metti(i, j, s);
                }
            }
        }

        copia.metti(r, c, segno);

        return copia.tris() == segno;
    }

    private boolean vinceGrande(UltimateTris partita,
                                int rg, int cg, Segno segno) {

        Griglia<Segno> vincitori = new Griglia<>(3, 3);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Segno v = partita.getVincitore(i, j);

                if (v != null) {
                    vincitori.metti(i, j, v);
                }
            }
        }

        vincitori.metti(rg, cg, segno);

        return vincitori.tris() == segno;
    }
}
