package com.example.quicktow;

public class OneClassUser {

    int id;
    String patentid, onone, ontwo, onthree,onfour,onfive;


    public OneClassUser(String onone, String ontwo, String onthree, String onfour, String onfive) {
        //this.patentid = patentid;
        this.onone = onone;
        this.ontwo = ontwo;
        this.onthree = onthree;
        this.onfour=onfour;
        this.onfive=onfive;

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

    public void setId(int id) {
        this.id = id;
    }

    public void setPatentid(String patentid) {
        this.patentid = patentid;
    }

    public void setOnone(String onone) {
        this.onone = onone;
    }

    public void setOntwo(String ontwo) {
        this.ontwo = ontwo;
    }

    public void setOnthree(String onthree) {
        this.onthree = onthree;
    }

    public void setOnfour(String onfour) {
        this.onfour = onfour;
    }

    public void setOnfive(String onfive) {
        this.onfive = onfive;
    }

    public String getOnfour() {
        return onfour;
    }

    public String getOnfive(){return onfive;}


}
