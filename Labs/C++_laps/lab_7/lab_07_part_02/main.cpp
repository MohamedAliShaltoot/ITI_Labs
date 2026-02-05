#include <iostream>

using namespace std;

class Complex {

private :
    int real ;
    int img ;

public :

    Complex(){
    cout << "Constructor #1" << endl ;
    }
     Complex(int x , int y){
         real = x ;
         img = y ;
    cout << "Constructor #2" << endl ;
    }
 Complex(int x ){
         real = x ;
         img = 8 ;
    cout << "Constructor #3" << endl ;
    }

    void SetReal(int _real)
    {
        real=_real;
    }

    int GetReal() const
    {
        return real;
    }
    void SetImg(int _img)
    {
        img=_img;
    }
    int GetImg() const
    {
        return img;
    }
    void Print()
{
    if (real == 0 && img == 0)
    {
        cout << "0" << endl;
}
    else if (real == 0)
    {
        if (img == 1)
            cout << "i" << endl;
        else if (img == -1)
            cout << "-i" << endl;
        else
            cout << img << "i" << endl;
}
    else if (img == 0)
    {
        cout << real << endl;
}
    else
    {
        cout << real;
        if (img == 1)
            cout << "+i" << endl;
        else if (img == -1)
            cout << "-i" << endl;
        else if (img> 0)
            cout << "+" << img << "i" << endl;
        else
            cout << img << "i" << endl;
}

}

    Complex add ( Complex  left){
        Complex result ;
        result.real = this->real + left.real ;
        result.img = this->img + left.img;
        return result ;

    }

    ~Complex(){

    cout << "Destructor Called" << endl ;
    }

};


Complex AddComplex( Complex left, Complex right)
{
    Complex result;
    int r=left.GetReal()+right.GetReal();
    int i=left.GetImg()+right.GetImg();
    result.SetReal(r);
    result.SetImg(i);
    return result;
}



int main()
{
  Complex c1 , c2(5,3) , c3(5) ;
  c1 = c2.add(c3);

    return 0;
}
