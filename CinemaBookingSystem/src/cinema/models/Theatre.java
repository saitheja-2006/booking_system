package models;

public class Theatre {
    private String name;
    private String address;
    private Show[] shows;

    public Theatre(String name, String address, Show[] shows) {
        this.name = name;
        this.address = address;
        this.shows = shows;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public Show[] getShows() { return shows; }
}