
//real, img, add , sub


 class Complex{
	
	//attributes
 
	private int img;
	private int real;
	
	//constructors
	public Complex(){
		img=real=0;
		
	}
	
	public Complex(int _real,int _img){
		real=_real;
		img=_img;
	
	}
	
	//setters
	public void setReal(int _real){
		real=_real;
	}
		
	
	public void setImg(int _img){
		img=_img;
	}
	
	//getters
	public int getReal(){
	
		return real;
	}
	public int getImg(){
		
		return img;
	}
	// methods
	
	
	public Complex add(Complex right){
		Complex res= new Complex(this.real + right.real,this.img + right.img ) ;
		return res;
		
	}
	
	public static Complex add(Complex left,Complex right){
		Complex res= new Complex(left.real + right.real,left.img + right.img ) ;
		return res;
		
	}
	
	
	
	
	
	
	public Complex sub(Complex right){
		
		Complex res= new Complex(this.real - right.real,this.img - right.img ) ;
		// Quetion here ????
		// ليه هنا بيعترض علي ال res
		// بيقول متعملهاش قيمه
		//res.setReal( this.real + right.real);
		//res.setImg( this.img + right.img);
		
		return res;
		
	}
	
	public static Complex sub(Complex left,Complex right){
		Complex res= new Complex(left.real - right.real,left.img - right.img ) ;
		return res;
		
	}
	
	
	
	public void printDetails()
{
    if (real == 0 && img == 0)
    {
		System.out.println("0");
      
}
    else if (real == 0)
    {
        if (img == 1)
			System.out.println("i");
           
        else if (img == -1)
            System.out.println("-i");
        else
            System.out.println(img+"i");
}
    else if (img == 0)
    {
		System.out.println(real);
       
}
    else
    {
        System.out.print(real);
        if (img == 1)
                System.out.println("+i");
        else if (img == -1)
                System.out.println("-i");
        else if (img> 0)
			    System.out.println("+"+img+"i");
           
        else
                System.out.println("i");
}
}
}

class Main{

public static void main(String [] args ){
	// objs with parameter constructor
	
Complex s1 = new Complex(2,6);


// objs with default constructor

Complex s2 = new Complex();
s2.setReal(0);
s2.setImg(-6);

Complex s3 = s1.add(s2);
Complex s4 = s1.sub(s2);

Complex s5 = Complex.add(s1,s4);
Complex s6 = Complex.sub(s1,s2);

 System.out.print("s1:");
s1.printDetails();

 System.out.print("s2:");
s2.printDetails();

 System.out.print("s3:");
s3.printDetails();

 System.out.print("s4:");
s4.printDetails();

 System.out.print("s5:");
s5.printDetails();

 System.out.print("s6:");
s6.printDetails();





}

}