package org.example;

public class Joke {
    private String type;
    private String setup;
    private String punchline;
    private Integer id;

    public Joke(String type, String setup, String punchline, Integer id) {
        this.type = type;
        this.setup = setup;
        this.punchline = punchline;
        this.id = id;
    }

    public String getSetup() {
        return setup;
    }

    public String getPunchline() {
        return punchline;
    }
}
