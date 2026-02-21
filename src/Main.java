import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        // INSERÇÕES DE DADOS DO USUARIO
        System.out.println("Renda anual com salário: ");
        double rendaAnualSalario = sc.nextDouble();
        System.out.println("Renda anual com prestação de serviço: ");
        double rendaAnualPrestacaoServico = sc.nextDouble();
        System.out.println("Renda anual com ganho de capital: ");
        double rendaAnualGanhoCapital = sc.nextDouble();
        System.out.println("Gastos médicos: ");
        double gastosMedicos = sc.nextDouble();
        System.out.println("Gastos educacionais: ");
        double gastosEducacionais = sc.nextDouble();

        double salarioMensal = rendaAnualSalario / 12;
        double impostoSalario = 0;
        double impostoPrestacaoServico =0;
        double impostoGanhoCapital = 0;

        if(salarioMensal < 3000) {
            impostoSalario = 0;
        } else if(salarioMensal >= 3000 && salarioMensal < 5000) {
            impostoSalario = (salarioMensal * 10) / 100;
        } else if(salarioMensal >= 5000) {
            impostoSalario = (salarioMensal * 20) / 100;
        } else {
            impostoSalario = 0;
        }

        double impostoTotalSalario = impostoSalario * 12;

        if(rendaAnualPrestacaoServico > 0) {
            impostoPrestacaoServico = (rendaAnualPrestacaoServico * 15) / 100;
        } else {
            impostoPrestacaoServico = 0;
        }

        if(rendaAnualGanhoCapital > 0) {
            impostoGanhoCapital = (rendaAnualGanhoCapital * 20) / 100;
        } else {
            impostoGanhoCapital = 0;
        }

        double maximoDedutivel = (impostoTotalSalario + impostoGanhoCapital + impostoPrestacaoServico)*30 / 100;
        double gastosDedutiveis = gastosMedicos+gastosEducacionais;
        double impostoBrutoTotal = impostoTotalSalario+impostoGanhoCapital+impostoPrestacaoServico;
        double abatimento = 0;

        if(gastosDedutiveis > maximoDedutivel) {
            abatimento = maximoDedutivel;
        } else {
            abatimento = gastosDedutiveis;
        }

        double impostoDevido = impostoBrutoTotal - abatimento;

        System.out.println("-----------------------------------------------");
        System.out.println("RELATÓRIO DE IMPOSTO DE RENDA");
        System.out.println("==================");
        System.out.println("CONSOLIDADO DE RENDA: ");
        System.out.printf("Imposto sobre salario: %.2f%n", impostoTotalSalario);
        System.out.printf("Imposto sobre serviços: %.2f%n", impostoPrestacaoServico);
        System.out.printf("Imposto sobre ganho de capital: %.2f%n", impostoGanhoCapital);
        System.out.println("==================");
        System.out.println("DEDUÇÕES: ");
        System.out.printf("Máximo dedutível: %.2f%n" ,maximoDedutivel);
        System.out.printf("Gastos dedutíveis: %.2f%n" ,gastosDedutiveis);
        System.out.println("==================");
        System.out.println("RESUMO: ");
        System.out.printf("Imposto bruto total: %.2f%n" ,impostoBrutoTotal);
        System.out.printf("Abatimento: %.2f%n" ,abatimento);
        System.out.printf("Imposto devido: %.2f%n", impostoDevido);
        System.out.println("-----------------------------------------------");

        sc.close();
    }
}
