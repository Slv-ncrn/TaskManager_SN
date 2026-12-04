package it.Enumeration;

public enum TaskStatus {
    TODO("Da iniziare"),
    IN_PROGRESS("In svolgimento"),
    COMPLETED("Competata!");

    private final String description;

    TaskStatus(final String label) {
        this.description = label;
    }
    public final String getDescription() {
        return this.description;
    }
}