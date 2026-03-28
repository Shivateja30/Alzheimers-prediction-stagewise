package com.alzheimer.alzheimers.model;



    public class Patient {

        private String name;
        private String id;
        private String gender;
        private String genetics;
        private int mmse;
        private int mta;
        private String ptau;
        private int lsmt;
        private double sleepHours;
        private int heartRate;

        // getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }

        public String getGenetics() { return genetics; }
        public void setGenetics(String genetics) { this.genetics = genetics; }

        public int getMmse() { return mmse; }
        public void setMmse(int mmse) { this.mmse = mmse; }

        public int getMta() { return mta; }
        public void setMta(int mta) { this.mta = mta; }

        public String getPtau() { return ptau; }
        public void setPtau(String ptau) { this.ptau = ptau; }

        public int getLsmt() { return lsmt; }
        public void setLsmt(int lsmt) { this.lsmt = lsmt; }
        public double getSleepHours() { return sleepHours; }
        public void setSleepHours(double sleepHours) { this.sleepHours = sleepHours; }

        public int getHeartRate() { return heartRate; }
        public void setHeartRate(int heartRate) { this.heartRate = heartRate; }
    }
