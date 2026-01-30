package calculoMedia;

public class media {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double n1=10, n2=8, n3=7, n4=8;
		double media=(n1+n2+n3+n4)/4;
		String nome;
		nome= "Gabreily";
		
		
		double lado=20;
		double area= lado * lado;
		
		double raio=4;
		double pi= Math.PI;
		double areacircular = pi * raio * raio;

		double dimaior=15, dimenor=5;
		double arealosango =  dimaior * dimenor /2;
		
		double basemaior=10, basemenor=5, h=15;
		double areatrapezio = ((basemaior + basemenor) * h) /2; 
		
		double base=8, altura=10;
		double areatriangulo= (base * altura) /2;
		
		double valor=1000.00, taxa=0.05;
		int tempo=8;
		double jurossimples= valor * taxa * tempo;
		
		
		int tempocom=8;
		double capital=2000.00, taxacom=0.05;
		double montante = capital * Math.pow((1 + taxacom), tempocom);
		String formatado = String.format("%.2f", montante);
		
		System.out.println("A média do(a) aluno(a) "+nome+" é:"+media);
		System.out.println("------------------------------------------");
		System.out.println("");
		System.out.println("A área do quatrado é "+area);
		System.out.println("----------------------------------------");
		System.out.println("");
		System.out.println("A área do circulo é:"+areacircular);
		System.out.println("--------------------------------------");
		System.out.println("");
		System.out.println("A área do losango é:"+arealosango);
		System.out.println("----------------------------------");
		System.out.println("");
		System.out.println("A área do trapézio é: "+areatrapezio);
		System.out.println("-------------------------------------");
		System.out.println("");
		System.out.println("A área do triângulo é:"+areatriangulo);
		System.out.println("--------------------------------------");
		System.out.println("");
		System.out.println("O valor do juros simples é R$ : "+jurossimples);
		System.out.println("------------------------------------------");
		System.out.println("");
		System.out.printf("O valor do juros composto é R$ : %.2f " ,montante);
		
		
	}

}
