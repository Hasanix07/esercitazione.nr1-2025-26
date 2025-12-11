## **GiocaNumeri – Gioco a numeri con thread in Java**

Questo progetto implementa un semplice gioco di indovinare il numero utilizzando il multithreading in Java.
Ogni giocatore è rappresentato da un thread che comunica con un gestore centrale, responsabile dell’estrazione del numero vincente e della verifica delle scelte dei giocatori.

---

## **Struttura del progetto**

Il progetto è composto da tre classi principali:

### ### **1. `GestoreGioco`**

Responsabile della logica centrale del gioco.
Funzioni principali:

* Genera casualmente il **numero vincente** all’avvio del programma.
* Fornisce un metodo `verifica(int num)` che valuta se il numero scelto da un giocatore corrisponde al numero estratto.
* Comunica l’esito della verifica tramite messaggi testuali.

---

### **2. `Giocatore` (extends `Thread`)**

Rappresenta un giocatore del gioco, gestito come thread indipendente.
Ogni giocatore:

* Possiede un nome identificativo.
* Saluta tramite il metodo `comunica()`.
* Richiede all’utente l’inserimento di un numero tramite tastiera.
* Passa il numero scelto al `GestoreGioco` tramite il metodo `verifica()`.
* Esegue tutto il suo comportamento nel metodo `run()`.

L’uso dei thread consente di eseguire più giocatori in parallelo, anche se la presenza di input da tastiera condiviso può generare competizione o conflitti di lettura.

---

### **3. `GiocaNumeri`**

Contiene il metodo `main()` ed è il punto di avvio dell’applicazione.

Le sue responsabilità sono:

* Inizializzare il gioco stampando un messaggio introduttivo.
* Creare un’istanza di `GestoreGioco`.
* Creare e avviare i thread dei giocatori.
* Attendere la terminazione dei thread tramite `join()`.
* Stampare un messaggio finale di chiusura del gioco.

---

## **Funzionamento del gioco**

1. L’applicazione stampa l’intestazione del gioco.
2. Il `GestoreGioco` genera casualmente un numero vincente compreso tra 0 e 10.
3. Vengono creati due giocatori (ma il numero può essere esteso liberamente).
4. Ogni giocatore, come thread indipendente:

   * si presenta
   * chiede all’utente di inserire un numero
   * invia il numero al gestore tramite `gg.verifica()`
5. Il gestore comunica a ciascun giocatore se ha vinto oppure no.
6. Il programma attende che tutti i thread terminino.
7. Viene mostrato il messaggio conclusivo del gioco.

---

## **Compilazione ed esecuzione**

### **1. Compilazione**

Da terminale, nella cartella contenente i file `.java`:

```bash
javac GiocaNumeri.java Giocatore.java GestoreGioco.java
```

### **2. Esecuzione**

```bash
java GiocaNumeri
```

---

## Nota importante sul multithreading

Il gioco utilizza più thread che leggono simultaneamente da **System.in** tramite `Scanner`.
In un ambiente reale questo può provocare:

* conflitti nella lettura dell’input
* blocchi o comportamenti non deterministici

Il progetto è quindi da considerarsi **dimostrativo** per le basi del multithreading, non un sistema di input concorrente completamente sicuro.

---
