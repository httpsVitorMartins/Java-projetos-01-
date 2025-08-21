package programa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Func_Tercerizado;
import entities.Funcionario;

public class programa {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Funcionario> list = new ArrayList<>();
		
		System.out.println("Informe a quantidade de funcionarios: ");
		int n =sc.nextInt();
		
		for(int i=1; i <= n ;i++){
			System.out.println("Funcionario #"+ i +" Dados: ");
			System.out.println("Funcionario tercerizado? (s/n):");
			 char m = sc.next().charAt(0);
			 System.out.println("Name: ");
				sc.nextLine();
				String nome = sc.nextLine();
				System.out.println("Hours: ");
				int hrs = sc.nextInt();
				System.out.println("Valor por hora: ");
				double vlr_hr = sc.nextDouble();
				
				if(m == 's') {
				    System.out.println("Informe o adicional: ");
				    double adicional = sc.nextDouble();
				    list.add(new Func_Tercerizado(nome, (float) vlr_hr, hrs, adicional));
				} else {
				    list.add(new Funcionario(nome, (float) vlr_hr, hrs));
				}

		}
		System.out.println();
		System.out.println("PAGAMENTO:");
		for (Funcionario emp : list) {
			System.out.println(emp.getNome() + " - $ " + String.format("%.2f", emp.Pagamento()));
		}
		
		sc.close();
	}
}
