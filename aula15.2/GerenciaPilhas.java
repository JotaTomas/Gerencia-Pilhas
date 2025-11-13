import java.util.Random;

class No {
    int valor;
    No prox;

    No(int v) {
        valor = v;
        prox = null;
    }
}

class Pilha {
    private No topo;

    public Pilha() {
        topo = null;
    }

    public void push(int v) {
        No novo = new No(v);
        novo.prox = topo;
        topo = novo;
    }

    public Integer pop() {
        if (topo == null) return null;
        int v = topo.valor;
        topo = topo.prox;
        return v;
    }

    public Integer peek() {
        if (topo == null) return null;
        return topo.valor;
    }

    public boolean vazia() {
        return topo == null;
    }

    public void imprimir() {
        No aux = topo;
        while (aux != null) {
            System.out.println(aux.valor);
            aux = aux.prox;
        }
    }
}

public class GerenciaPilhas {

    public static void main(String[] args) {
        Random rand = new Random();

        Pilha p1 = new Pilha();
        Pilha p2 = new Pilha();
        Pilha p3 = new Pilha();

        // ----------------------------
        //          FASE 1
        // ----------------------------
        System.out.println("\n=== FASE 1 ===");

        for (int i = 0; i < 100; i++) {
            int n = rand.nextInt(9) + 1;

            if (n >= 1 && n <= 3)
                p1.push(n);
            else if (n >= 4 && n <= 6)
                p2.push(n);
            else
                p3.push(n);
        }

        System.out.println("Pilha 1 (1 a 3):");
        p1.imprimir();
        System.out.println("\nPilha 2 (4 a 6):");
        p2.imprimir();
        System.out.println("\nPilha 3 (7 a 9):");
        p3.imprimir();

        // ----------------------------
        //          FASE 2
        // ----------------------------
        System.out.println("\n=== FASE 2 ===");

        boolean parar = false;

        for (int i = 0; i < 100; i++) {
            int sorteado = rand.nextInt(3) + 1; // 1,2 ou 3

            if (p1.vazia() || p2.vazia() || p3.vazia()) {
                System.out.println("\nO programa foi encerrado porque alguma das pilhas está vazia.");
                parar = true;
                break;
            }

            int v1, v2;

            // Retirar valores das outras duas pilhas
            switch (sorteado) {
                case 1:
                    v1 = p2.pop();
                    v2 = p3.pop();
                    System.out.println("\nEmpilhando os números " + v1 + " e " + v2 + " na pilha 1");
                    p1.push(v1);
                    p1.push(v2);
                    break;

                case 2:
                    v1 = p1.pop();
                    v2 = p3.pop();
                    System.out.println("\nEmpilhando os números " + v1 + " e " + v2 + " na pilha 2");
                    p2.push(v1);
                    p2.push(v2);
                    break;

                case 3:
                    v1 = p1.pop();
                    v2 = p2.pop();
                    System.out.println("\nEmpilhando os números " + v1 + " e " + v2 + " na pilha 3");
                    p3.push(v1);
                    p3.push(v2);
                    break;
            }
        }

        if (!parar) {
            System.out.println("\nO programa foi encerrado porque os 100 números sorteados da fase 2 foram utilizados.");
        }

        // ----------------------------
        //      PILHAS FINAIS
        // ----------------------------
        System.out.println("\n=== PILHAS FINAIS ===");

        System.out.println("\nPilha 1:");
        p1.imprimir();

        System.out.println("\nPilha 2:");
        p2.imprimir();

        System.out.println("\nPilha 3:");
        p3.imprimir();
    }
}
