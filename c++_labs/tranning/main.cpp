#include <iostream>

using namespace std;



struct Complex {

private :
    int real;
    int img;

public:
    void SetReal(int _real)
    /*Complex *this*/

    {
    real =_real;
    /*
    or (*this).real=_real; or
    this->real=_real;
    */
    }
    void SetImg(int _img){
    img =_img;
    }

    int GetReal() const{  // const to ensure that the get will assign the const value.
    return real ;
    }

    int GetImg() const{
    return img ;
    }

    void print() {

    cout<< "complex form is : " << real << "+ "<< img << "i" << endl ;
    }

// member function
 Complex add(Complex right){
 Complex result;
// result.real = this->real + right.real;
 // result.img = this->img + right.img;

 // another way
 result.SetReal(this->real+right.real);
  result.SetImg(this->img+right.img);

 return result;
}

 /*
 here const keyword prevents right variable from change the value of c2 just getter the value not change it
 Complex add(const Complex& right){
 Complex result;
// result.real = this->real + right.real;
 // result.img = this->img + right.img;

 // another way
 result.SetReal(this->real+right.real);
  result.SetImg(this->img+right.img);

 return result;


 */


 //c1+c2
 Complex operator+(const Complex& right){
Complex result;
 result.real = real +right.real;
 result.img = img + right.img;

     return result;

     // here this code not work why?
     /*

     return Complex(this->real+right.real,this->img+right.img); // there is no ctor has two values
     */

 }

  //++c1
 Complex operator++(){
this->real ++;
this->img ++;

     return *this;
 }
 //c1++
 Complex operator++(int dummy){
     Complex result;
 result.real = this->real;
 result.img = this->img  ;
this->real ++;
this->img ++;

     return result;
 }


  //c1+10
 Complex operator+(int _num){
Complex result;
 result.real = real +_num;
 result.img = img ;

     return result;
 }
};

// stand-alone function
 Complex addComplex(Complex left,Complex right)  {
 Complex result;
 int real = left.GetReal() + right.GetReal();
 int img = left.GetImg() + right.GetImg();

 result.SetReal(real);
  result.SetImg(img);
 return result;

 }
int main()
{
    Complex c1 ,c2,c3,c4,c5,c6;
    c1.SetReal(3);
    c1.SetImg(4);

    ++c1;
       cout<<"value of c1 after ++c1: ";
    c1.print();
cout<<endl;
    c5=c1+10;
    cout<<"valur of c5: ";
    c5.print();

    c6=c1++;
    cout<<"valur of c6: ";
    c6.print();
    cout<<"value of c1 after c6= c1++: ";
    c1.print();
  //  cout<<"valur of : ";
   // cout<<c1.GetReal();
    int temp;
    cout << "Enter real part : " ;
    cin>>temp;
    c2.SetReal(temp);
    cout << "Enter imaginary part :" ;
    cin>>temp;
    c2.SetImg(temp);

    c1.print();
    cout << "####################" <<endl;
    c2.print();
cout << "####################" <<endl;
//c3=c1.add(c2);
c3=c1 + c2; //c1.operator(c2);
c3.print();
cout << "####################"<<endl;
c4=addComplex(c1,c2);
c4.print();
cout << "####################"<<endl;
c3.print();

    return 0;
}




















