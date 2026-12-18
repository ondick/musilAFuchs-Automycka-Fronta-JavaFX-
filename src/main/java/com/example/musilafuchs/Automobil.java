package com.example.musilafuchs;

public class Automobil {
    private String spz;
    private String nazevProgramu;
    private boolean voskovani;
    private int celkovaCena;

    public Automobil(String spz, String nazevProgramu, boolean voskovani, int celkovaCena) {
        this.spz = spz;
        this.nazevProgramu = nazevProgramu;
        this.voskovani = voskovani;
        this.celkovaCena = celkovaCena;
    }

    public String getSpz() {
        return spz;
    }

    public String getNazevProgramu() {
        return nazevProgramu;
    }

    public boolean isVoskovani() {
        return voskovani;
    }

    public int getCelkovaCena() {
        return celkovaCena;
    }

    @Override
    public String toString() {
        String voskText = voskovani ? "s voskem" : "bez vosku";
        return spz + " | " + nazevProgramu + " (" + voskText + ") – " + celkovaCena + " Kč";
    }
}