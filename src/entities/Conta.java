package entities;
import exception.RegraException;

public class Conta {
    private Integer numero;
    private String titular;
    private Double saldo;
    private Double limiteSaldo;

    private Conta(){

    }

    public Conta(Integer numero, String titular, Double saldo, Double limiteSaldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.limiteSaldo = limiteSaldo;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getLimiteSaldo() {
        return limiteSaldo;
    }

    public void setLimiteSaldo(Double limiteSaldo) {
        this.limiteSaldo = limiteSaldo;
    }

    public void deposito(double conta){
        saldo = saldo + conta;
    }

    public void saque(double conta){
        validarSaque(conta);
        saldo = saldo - conta;
    }

    private void validarSaque(double conta){
        if (conta > getLimiteSaldo()){
            throw new RegraException("Erro de saque: A quantia excede o limite de saque");

        }
        if (conta > getSaldo()){
            throw new RegraException("Erro de saque: Saldo insuficiente");

        }

    }
}
