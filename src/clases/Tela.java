
package clases;


public class Tela {

    private String codigo;
    private String tipo;
    private String color;
    private double metrosStock;
    private double stockMinimo;
    private double costoPorMetro;

    public Tela(String codigo, String tipo, String color, double metrosStock, double stockMinimo, double costoPorMetro) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.color = color;
        this.metrosStock = metrosStock;
        this.stockMinimo = stockMinimo;
        this.costoPorMetro = costoPorMetro;
    }

    public boolean descontarMetros(double metros) {
        if (metros <= metrosStock) {
            metrosStock -= metros;
            return true;
        }
        return false;
    }

    public boolean estaBajoMinimo() {
        return metrosStock < stockMinimo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getMetrosStock() {
        return metrosStock;
    }

    public void setMetrosStock(double metrosStock) {
        this.metrosStock = metrosStock;
    }

    public double getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(double stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public double getCostoPorMetro() {
        return costoPorMetro;
    }

    public void setCostoPorMetro(double costoPorMetro) {
        this.costoPorMetro = costoPorMetro;
    }
}

