package org.example.entities.keys;

import java.io.Serializable;
import java.util.Objects;

public class ProductKey implements Serializable {

    private String code;
    private int number;

    public ProductKey() {
    }

    public ProductKey(String code, int number) {
        this.code = code;
        this.number = number;
    }

    // equals and hashCode methods
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ProductKey that = (ProductKey) o;
        return number == that.number && Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, number);
    }

    // getters and setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}