package com.shiv.testing.service;

public class GSTService {

    private GSTProvider gstProvider;

    public GSTService() {
    }

    public GSTService(GSTProvider gstProvider) {
        this.gstProvider = gstProvider;
    }

    public int calculateGST(){
        System.out.println("Calculating GST");

        int rate = gstProvider.getGSTDetails();

        System.out.println("GST rate is: "+rate);

        return rate;
    }
}
