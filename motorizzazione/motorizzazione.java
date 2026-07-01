package motorizzazione;

public class motorizzazione {
    public static void main(String[] args) {
        String database = "motorizzazione\\database.csv";
        boolean cont = false, crea = true;
        int scelta2 = 0, idVeicolo = -1;
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        veicolo[] veicoli = new veicolo[100];
        int numeroVeicoli = carica(veicoli, database);

        while (crea) {
            System.out.println("quale servizio vuoi usare? (1: Crea veicolo, 2: Visualizza dettagli, 3: Visualizza lista veicoli, 4: Esci)");
            int scelta = scanner.nextInt();
            switch (scelta) {
                case 1:
                    System.out.println("Inserisci la marca del veicolo:");
                    String marca = scanner.next();
                    System.out.println("Inserisci il modello del veicolo:");
                    String modello = scanner.next();
                    System.out.println("Inserisci l'anno del veicolo:");
                    int anno = scanner.nextInt();
                    System.out.println("Inserisci il costo del veicolo:");
                    int costo = scanner.nextInt();
                    veicoli[numeroVeicoli] = new veicolo(marca, modello, anno, costo, numeroVeicoli);
                    numeroVeicoli++;
                    break;
                case 2:{
                    if(cont == false){
                        idVeicolo = -1;
                        cont = true;
                    }
                    while (cont) {
                        if (numeroVeicoli == 0) {
                            System.out.println("Nessun veicolo disponibile.");
                            cont = false;
                            scelta = 0;
                            break;
                        }
                        if(idVeicolo == -1){
                            System.out.println("Quale veicolo vuoi visualizzare? (inserisci l'id)");
                            idVeicolo = scanner.nextInt();
                        }
                        while (idVeicolo > numeroVeicoli-1 || idVeicolo < 0) {
                            System.out.println("Scelta non valida. Riprova.");
                            idVeicolo = scanner.nextInt();
                        }
                    
                        System.out.println("Quale servizio vuoi usare? (1: Visualizza prezzo, 2: Calcola sconto, 3: elimina veicolo, 4: Esci)");
                        scelta2 = scanner.nextInt();
                        switch (scelta2) {
                            case 1:
                                System.out.println("Prezzo: " + veicoli[idVeicolo].getCosto());
                                break;
                            case 2:
                                System.out.println("Inserisci la percentuale di sconto:");
                                double percentuale = scanner.nextDouble();
                                while (percentuale < 0 || percentuale > 100) {
                                    System.out.println("Percentuale non valida. Riprova.");
                                    percentuale = scanner.nextDouble();
                                    
                                }
                                System.out.println("Il prezzo scontato è: " + veicoli[idVeicolo].sconto(percentuale));
                                break;
                            case 3:
                                for (int i = idVeicolo; i < numeroVeicoli - 1; i++) {
                                    veicoli[i] = veicoli[i + 1];
                                }
                                veicoli[numeroVeicoli - 1] = null;
                                numeroVeicoli--;
                                idVeicolo = -1;
                                System.out.println("Veicolo eliminato.");
                                cont = false;
                                break;
                            case 4:
                                cont = false;
                                break;
                            default:
                                System.out.println("Scelta non valida. Riprova.");
                        
                        }
                    }
                    break;
                }
                    
                case 3:
                    if(numeroVeicoli == 0) {
                        System.out.println("Nessun veicolo disponibile.");
                        break;
                    }
                    System.out.println("Listato dei veicoli:");
                    for (int i = 0; i < numeroVeicoli; i++) {
                        System.out.println("ID: " + veicoli[i].getId() + ", Marca: " + veicoli[i].getMarca() + ", Modello: " + veicoli[i].getModello() + ", Anno: " + veicoli[i].getAnno());
                    }
                    break;
                case 4:
                    crea = false;
                    break;
                default:
                    System.out.println("Scelta non valida. Riprova.");
            }

        }
    salva(veicoli, numeroVeicoli, database);
    scanner.close();
    }
    static int carica(veicolo[] veicoli, String filePath) {
        int index = 0;
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String marca = parts[1];
                    String modello = parts[2];
                    int anno = Integer.parseInt(parts[3]);
                    int costo = Integer.parseInt(parts[4]);
                    veicoli[index] = new veicolo(marca, modello, anno, costo, id);
                    index++;
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Errore durante il caricamento dei dati: " + e.getMessage());
        }
        return index;
    }
    static void salva(veicolo[] veicoli, int numeroVeicoli, String filePath) {
        try (java.io.FileWriter writer = new java.io.FileWriter(filePath)) {
            for (int i = 0; i < numeroVeicoli; i++) {
                writer.write(veicoli[i].getId() + "," + veicoli[i].getMarca() + "," + veicoli[i].getModello() + "," + veicoli[i].getAnno() + "," + veicoli[i].getCosto() + "\n");
            }
        } catch (java.io.IOException e) {
            System.out.println("Errore durante il salvataggio dei dati: " + e.getMessage());
        }
    }
}
