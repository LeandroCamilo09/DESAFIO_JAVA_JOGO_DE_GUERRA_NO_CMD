import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //SCANNER
        Scanner scanner= new Scanner(System.in);

        // INTRODUÇÃO
        System.out.println("=======================================================================");
        System.out.println("GUERRA MALDITA COPIA: A JORNADA DO SOFRIMENTO - BY: LEANDRO CAMILO DEV");
        System.out.println("=======================================================================");
        System.out.println();
        System.out.println("Ano 2077. O planeta virou um esgoto fervendo de merda.");
        System.out.println("Tudo fede a morte. Os poucos vivos são só zumbis com fuzil.");
        System.out.println("E você, verme miserável, levanta no meio do caos. Parabéns.");
        System.out.println();
        System.out.println("Aperta logo o ENTER seu bosta...");
        scanner.nextLine();
        // NOME DO JOGADOR
        System.out.println("Qual seu nome, verme miserável:");
        String nome = scanner.nextLine();
        System.out.println();
        if (nome == ""){
            nome="Indigente";
        }

        //CRIANDO FASES
        Fases Fase1 = new Fases(
                "FASE 1 - O INFERNO COMEÇA",
                "Pegar a arma toda fodida",
                "Ler a carta da sua mãe",
                "Comer terra como um doente",
                "Boa,"+ nome +". Pegou uma arma que parece um cano de esgoto. Vai falhar na hora H",
                "Ela acreditava em você. Tonta. Morreu esperando você virar alguém. Triste pra caralho.",
                "Devora barro como se fosse caviar. Tá surtado já."
        );

        Fases Fase2 = new Fases(
                "FASE 2 - O BERRO DA MORTE",
                "Gritar feito um desesperado",
                "Ficar calado igual um rato",
                "Se cagar inteiro",
                "O eco volta com um tiro. Pegou de raspão. Quase virou mingau.",
                "Parabéns, a morte gosta de silêncio também.",
                "Não adiantou porra nenhuma, só piorou o cheiro em volta."
        );

        Fases Fase3 = new Fases(
                "FASE 3 - OS MALDITOS RESTOS",
                "Fuçar o cadáver",
                "Chutar um crânio",
                "Se cagar inteiro",
                "Achou um isqueiro, um olho de vidro e sua dignidade no lixo.",
                "Quebrou o pé, imbecil. Quer medalha de burrice?",
                "Lágrimas com sangue e lama. Cena de novela do inferno."
        );

        Fases Fase4 = new Fases(
                "O ESCONDERIJO",
                "Entrar na casa podre",
                "Esconder no lixo",
                "Rir do nada como um lunático",
                "Tem comida vencida, barata dançando tango e um rato te encarando.",
                "Você agora cheira igual ao que é: merda.",
                "Começa a rir igual um coringa de esgoto. Tá doido mesmo."
        );

        Fases Fase5 = new Fases(
                "O ESCONDERIJO",
                "Ligar o rádio com cuspe e isqueiro",
                "Destruir o rádio",
                "Fazer beatbox",
                "Funciona! A voz diz: 'Vaza pro norte, antes que se foda de vez.",
                "Inacreditável. Você destruiu sua única chance de contato. Animal.",
                "Você tá achando que é show de talento? Cala essa boca, !"
        );

        Fases Fase6 = new Fases(
                "FASE 6 - CAMINHO DO INFERNO",
                "Ir pro norte",
                "Ir pro sul, tipo burro",
                "Ficar parado igual poste",
                "Você pisa numa mina. Perde a perna mas ganha XP em dor.",
                "O inimigo te pega de calça abaixada. Virou refém em 3 segundos.",
                "BANG! Uma granada te lembra que guerra não é lugar de estátua."
        );

        Fases Fase7 = new Fases(
                "FASE 7 - FASE 7 - SÓ LANCE ERRADO",
                "Tomar decisão idiota",
                "Tentar fingir que tá tudo bem",
                "Conversar com uma barata",
                "Você conseguiu ser mais burro que o normal. Impressionante.",
                "Spoiler: Não tá. Tudo continua uma merda.",
                "Ela responde mais que seus amigos. Mundo tá doido."
        );

        //Executando fazes
        Fase1.iniciarFase();
        Fase2.iniciarFase();
        Fase3.iniciarFase();
        Fase4.iniciarFase();
        Fase5.iniciarFase();
        Fase6.iniciarFase();
        Fase7.iniciarFase();

        // MSG DE AGRADECIMENTO
        System.out.println("=================================================================================");
        System.out.println("OBRIGADO POR JOGAR, "+nome+". ESPERO QUE TENHA SE DIVERTIDO! SE NÃO, FODA-SE! \uD83D\uDC7A");
        System.out.println("=================================================================================");

    }
}