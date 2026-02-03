package com.example.quicktow;

public class Feeback {

    int id;
    String patentid, onone, ontwo, onthree,onfour,onfive;


    public Feeback(String onone, String ontwo, String onthree, String onfour) {
        //this.patentid = patentid;
        this.onone = onone;
        this.ontwo = ontwo;
        this.onthree = onthree;
        this.onfour=onfour;

    }


    public String getOnone() {
        return onone;
    }

    public String getOntwo() {
        return ontwo;
    }

    public String getOnthree() {
        return onthree;
    }

    public String getOnfour() {
        return onfour;
    }



}
