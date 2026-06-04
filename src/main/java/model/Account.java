package model;

import org.springframework.beans.factory.annotation.Value;

public class Account {

    private int id;
    private int user_id;
    private int moneyAmount;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getMoneyAmount() {
        return moneyAmount;
    }

    public void setMoneyAmount(int moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    public Account(int id,int user_id,int moneyAmount) {
        this.id = id;
        this.user_id = user_id;
        this.moneyAmount = moneyAmount;
    }
    public Account(){};

    @Override
    public String toString(){
        return "id: "+id+", user_id: "+user_id+",money: "+moneyAmount;
    }
}
