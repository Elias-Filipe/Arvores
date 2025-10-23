public class Arvore {

    private No raiz;
    private int tamanho;

    //método para adicionar números a árvore--------------------**
    public void adicionar(int valor){
        No no = new No(valor);

        //inicializar reiz se necessário
        if (raiz == null){
            raiz = no;
            return;
        }

        No atual = raiz;
        No anterior = atual;

        //encontrar ultimos galhos da árvore
        while (atual != null){ //pode ocorrer um erro aqui+_+_++_+++
            anterior = atual;
            //se for menor que a raiz
            if (valor < atual.getValor()){
                atual = atual.getEsquerda();
                if (atual == null){
                    anterior.setEsquerda(no);
                    return;
                }
                //se for maior que a raiz
            }else if (valor > atual.getValor()){
                atual = atual.getDireita();
                if (atual == null){
                    anterior.setDireita(no);
                    return;
                }
                //se o número já estiver sido inserido
            }else {

                System.out.println("Valor já existente");

                return;
            }
        }

    }

//=====================[Métodos de procura]======================//
    public void imprimirNo(int valor){
        No no = procurar(valor);
        if (no == null){
            System.out.println("Elemento não encontrado");
            return;
        } else {
            System.out.println(valor + " foi encontrado");
        }
    }

    //método para procurar um nó-----------------*********
    public No procurar(int valor){
        No atual = raiz;
        while (atual != null){
            if (valor == atual.getValor()){
                return atual;
            }else if (valor < atual.getValor()){
                atual = atual.getEsquerda();
            } else {
                atual = atual.getDireita();
            }

        }
        return null;
    }

    //método para achar o nó anterior -------------*********
    public No acharAnterior(No raiz, No no){

        No anterior = null;
        No atual = raiz;

        while (atual != null && atual != no){
            anterior = atual;
            if (no.getValor() < atual.getValor()){
                atual = atual.getEsquerda();
            } else {
                atual = atual.getDireita();
            }
        }
        return anterior;
    }

    public No acharProximo(No no) {
        No proximo = no;
        No atual = no.getDireita();

        while (atual != null) {
            proximo = atual;
            atual = atual.getEsquerda();
        }

        if (proximo != no.getDireita()) {
            No proximoAnterior = acharAnterior(no, proximo);
            proximoAnterior.setEsquerda(proximo.getDireita());
            proximo.setDireita(no.getDireita());
        }
        return proximo;
    }
//------------------------[Métodos de procura]---------------------//

//================[Métodos de identificação dos filhos]==================//
    //método para saber se o nó é uma folha --------------********
    public boolean folha(No no){
        return no.getEsquerda() == null && no.getDireita() == null;
    }

    //método para saber se o nó é filho único -----------********
    public boolean filhoUnico(No no){
        return no.getEsquerda() == null && no.getDireita() != null || no.getDireita() == null && no.getEsquerda() != null;
    }
//----------------[Métodos de identificação dos filhos]------------------//

//=======================[Métodos de remocao]======================//
    //método para excluir um nó folha
    public void removerFolha(No no, No anterior){
        if (no == raiz){
            raiz = null;
        } else if (no == anterior.getEsquerda()){
            anterior.setEsquerda(null);
            } else {
            anterior.setDireita(null);
        }
    }

    //método para excluir um nó que tenha um filho-----------*******
    public void removerFilhoUnico(No no, No anterior){
        No filho = (no.getEsquerda() != null) ? no.getEsquerda() : no.getDireita();
        if (no == raiz){
            raiz = filho;
        } else if (filho.getEsquerda() == no) {
            anterior.setEsquerda(filho);
        } else{
            anterior.setDireita(filho);
        }
    }

    //método para excluir um nó que tenha dois filhos
    public void removerDoisFihos(No no){
        No proximo = acharProximo(no);

        if (no == raiz) {
            raiz = proximo;
        } else {
            No anterior = acharAnterior(raiz, no);
            if (anterior.getEsquerda() == no){
                anterior.setEsquerda(proximo);
            } else {
                anterior.setDireita(proximo);
            }
        }

        proximo.setEsquerda(no.getEsquerda());
        if (proximo != no.getDireita()){
            proximo.setDireita(no.getDireita());
        }
    }

    //Método para remover o nó ------------------**********
    public void remover(int valor){
        No no = procurar(valor);
        if (no == null){
            System.out.println("Elemento não encontrado");
            return;
        }

        No anterior = acharAnterior(raiz, no);

        if (folha(no)){
            removerFolha(no, anterior);
        } else if (filhoUnico(no)){
            removerFilhoUnico(no, anterior);
        } else {
            removerDoisFihos(no);
        }

    }
//-----------------------[Métodos de remocao]---------------------//

//=======================[Métodos de impressão ordenada]======================//
    public void posOrdem(No no){
        if (no != null) {
            posOrdem(no.getEsquerda());
            posOrdem(no.getDireita());
            System.out.print(no.getValor() + " ");
        }
    }

    public void preOrdem(No no){
        if (no != null) {
            System.out.print(no.getValor()+ " ");
            preOrdem(no.getEsquerda());
            preOrdem(no.getDireita());
        }
    }

    public void emOrdem(No no){
        if (no != null) {
            emOrdem(no.getEsquerda());
            System.out.print(no.getValor()+ " ");
            emOrdem(no.getDireita());
        }
    }

    public void imprimirPreOrdem() {
        preOrdem(raiz);
        System.out.println();
    }
    public void imprimirEmOrdem() {
        emOrdem(raiz);
        System.out.println();
    }
    public void imprimirPosOrdem() {
        posOrdem(raiz);
        System.out.println();
    }
//------------------[Métodos de impressão ordenada]--------------------//

//==================[Árvore padrão]====================//
    public void iniciarArvore(){
        adicionar(10);
        adicionar(9);
        adicionar(8);
        adicionar(5);
        adicionar(4);
    }
//------------------[Árvore padrão]--------------------//

    //====================[getters and setters]====================//
    public No getRaiz() {
        return raiz;
    }

    public void setRaiz(No raiz) {
        this.raiz = raiz;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

}
