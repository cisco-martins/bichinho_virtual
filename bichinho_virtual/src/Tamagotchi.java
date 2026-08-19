public class Tamagotchi {

    private String nome;
    private int energia;
    private int fome;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEnergia(int energia) {
       if(energia >= 0 && energia <= 100){
           this.energia = energia;
       }else {
           IO.println("Digite um valor válido");
       }
    }


    public void setFome(int fome) {
        if(fome >= 0 && fome <= 100){
            this.fome = fome;
        }else {
            IO.println("Digite um valor válido");
        }
    }

    public void setHumor(String humor) {
        this.humor = humor;
    }

    public String getNome() {
        return nome;
    }

    public int getFome() {
        return fome;
    }

    public String getHumor() {
        int x = energia - fome;
        if (x > 75){
            return humor = "Muito Feliz";
        } else if (x >= 40){
            return humor = "Feliz";
        } else if (x >= 0) {
            return humor = "Normal";
        } else if (x > -30){
            return humor = "Cansado";
        }else{
            return humor = "Triste";
        }

    }

    private String humor;

    public int getEnergia(){
        return energia;
    }

    @Override
    public String toString() {
        return "Tamagotchi{" +
                "nome='" + nome + '\'' +
                ", energia=" + energia +
                ", fome=" + fome + getHumor() +
                ", humor='" + humor + '\'' +
                '}';
    }



    public Tamagotchi(String nome){
        this.nome = nome;
        energia = 50;
        fome = 50;
        humor = "normal";
    }

    public Tamagotchi(String nome, int energia, int fome, String humor) {
        this.nome = nome;
        this.energia = energia;
        this.fome = fome;
        this.humor = humor;
    }
}
