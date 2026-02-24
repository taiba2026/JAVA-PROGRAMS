class w1q3{
	public static void main(String [] args){
	double Fahr[]={105, 50, -40, 32, 0, 257, 318.2, 111.2};
	double cel;
	System.out.println("S.no\tFahrenheit\tCelsius");
	for(int i=0;i<Fahr.length;i++){
	cel=(Fahr[i]-32)/1.8;
	System.out.println((i+1)+"\t\t"+Fahr[i]+"\t\t"+cel);

}
}
}