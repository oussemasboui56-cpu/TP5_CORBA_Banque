package service;

import corbaBanque.*;
import java.util.*;

public  class BanqueImpl extends IBanqueRemotePOA {
    private Map<Long, Compte> comptes = new HashMap<>();
    private long dernierCode = 0;
    
    @Override
    public void creerCompte(Compte cpte) {
        dernierCode++;
        cpte.code = dernierCode;
        comptes.put(dernierCode, cpte);
        System.out.println("Compte créé : " + cpte.code + " - Solde : " + cpte.solde);
    }
    
    @Override
    public void verser(float mt, long code) {
        Compte c = comptes.get(code);
        if (c != null) {
            c.solde += mt;
            System.out.println("Versement de " + mt + " sur le compte " + code);
        }
    }
    
    @Override
    public void retirer(float mt, long code) {
        Compte c = comptes.get(code);
        if (c != null && c.solde >= mt) {
            c.solde -= mt;
            System.out.println("Retrait de " + mt + " du compte " + code);
        }
    }
    
    @Override
    public Compte getCompte(long code) {
        return comptes.get(code);
    }
    
    @Override
    public tabComptes getComptes() {
        tabComptes result = new tabComptes();
        for (Compte c : comptes.values()) {
            result.add(c);
        }
        return result;
    }
    
    @Override
    public double conversion(float mt) {
        return mt * 3.2;
    }
}