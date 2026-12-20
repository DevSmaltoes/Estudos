package maratonajava.javacore.classes.heranca.model;

public class Mago extends Jogador {
    public enum magias {
        FOGO(1) {

            @Override
            public String ataque() {
                return this + " lançou ataque de fogo";
            }

        },
        AR(2) {
            @Override
            public String ataque() {
                return this + " lançou ataque de fogo";
            }
        },
        ÁGUA(3) {
            @Override
            public String ataque() {
                return this + " lançou ataque de fogo";
            }
        },
        GELO(4) {
            @Override
            public String ataque() {
                return this + " lançou ataque de fogo";
            }
        };

        private int ValorMagiaInt;

        private magias(int ValorMagiaInt) {
            this.ValorMagiaInt = ValorMagiaInt;
        }

        public int getMagiaInt() {
            return ValorMagiaInt;
        }

        public abstract String ataque();
    }

    private int ExtraDamage = 3;
    private magias magia;

    @Override
    public String toString() {
        return "nome: " + this.nome + "\nvida: " + this.vida + "\nDano Extra: " + ExtraDamage + "\nmagia escolhida: "
                + magia;
    }

    @Override
    public void atacar() {
        System.out.println(this.nome+" atacou");
    }



    public Mago(String nome, int vida, Pocoes poção, magias magia) {
        super(nome, vida, poção);
        this.magia = magia;

    }

    public void LancarMagia() {
        System.out.println(this.getNome() + " lançou uma magia");
    }
}
