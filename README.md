# TaskFlow Manager (`TaskManager_SN`)

**TaskFlow Manager** è un'applicazione Java sviluppata a scopo didattico e formativo per mettere in pratica i principi fondamentali e avanzati della Programmazione ad Oggetti (OOP).

## Caratteristiche Principali

- **Gestione Task**: Creazione, tracciamento dello stato (`TODO`, `IN_PROGRESS`, `COMPLETED`) e priorità (da 1 a 5).
- **Coda di Priorità**: Elaborazione automatica dei task più urgenti tramite `PriorityQueue`.
- **Generici & Principio PECS**: Metodi per importazione ed esportazione sicura tramite Wildcards (`? extends` e `? super`).
- **Validazione & Reflection**: Annotazione custom `@NotNull` e motore di validazione a runtime via Reflection (`Validator`).
- **Gestione Eccezioni**: Eccezioni personalizzate Checked (`TaskNotFoundException`) ed Unchecked (`InvalidPriorityException`).
- **Test Automatizzati**: Suite di test unitari con **JUnit 5**.

## Requisiti e Struttura

- **Java**: 25
- **Build Tool**: Gradle
- **Testing**: JUnit 5

### Struttura del Progetto

text

```text
src/
├── main/
│   └── java/
│       └── it/
│           ├── MainTaskManager.java    # Driver dimostrativo da console
│           ├── Task.java               # Entità Task
│           ├── TaskManager.java        # Gestore delle collezioni
│           ├── Enumeration/            # TaskStatus (Enum)
│           ├── TaskExcep/              # Eccezioni personalizzate
│           ├── annotations/            # Annotazione @NotNull
│           └── validation/             # Validatore via Reflection
└── test/
    └── java/
        └── it/
            └── TaskManagerTest.java    # Test suite JUnit 5
```

## Come Eseguire il Progetto

### Compilazione ed Esecuzione Demo

Per avviare la classe demo da terminale:

bash

```bash
java -cp build/classes/java/main/ it.Controller.TaskController
```

### Esecuzione dei Test Unitari

Per eseguire la suite di test con JUnit 5:

bash

```bash
./gradlew test
```

## Interfaccia Grafica (MVC + Swing)

Il progetto integra una GUI desktop basata su **Java Swing**, seguendo il pattern architetturale **Model-View-Controller (MVC)**:

- **`it.View`****(****`TaskView`****,****`TaskViewObserver`****)**: interfacce pure, disaccoppiate da Swing, utilizzate per la comunicazione tra Vista e Controller.
- **`it.ImplView`****(****`SwingTaskView`****)**: implementazione grafica basata su `JFrame` e `BorderLayout`, che gestisce:
  - Inserimento di nuovi task (titolo e priorità).
  - Visualizzazione e aggiornamento dell'elenco dei task.
  - Completamento dei task tramite ID.
  - Barra di stato.
  - Finestre di errore tramite `JOptionPane`.
- **`it.Controller`****(****`TaskController`****)**: coordina Model (`TaskManager`) e View, gestendo gli eventi generati dall'utente e le eccezioni di dominio (`InvalidPriorityException`, `TaskNotFoundException`).