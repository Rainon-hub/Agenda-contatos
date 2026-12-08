static void adicionar(Scanner sc, ArrayList<String> nomes, ArrayList<String> tels) {
System.out.print("Nome: ");
String nome = sc.nextLine().trim();
if (nome.isEmpty()) {
System.out.println("Nome vazio!");
} else if (buscar(nomes, nome) != -1) {
System.out.println("Já existe!");
} else {
String tel;
do {
System.out.print("Telefone: ");
tel = sc.nextLine().trim();
} while (!telefoneValido(tel));
nomes.add(nome);
tels.add(tel);
}
}
