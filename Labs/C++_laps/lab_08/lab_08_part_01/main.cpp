#include <iostream>

using namespace std;


class Complex
{
    private:
    int real;
    int img;
    public:
    void SetReal(int _real)
    {
        this->real=_real;
    }
    int GetReal() const
    {
        return this->real;
    }
    void SetImg(int _img)
    {
        img=_img;
    }
    int GetImg() const
    {
        return (*this).img;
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
    Complex Add(Complex right)
    {
        Complex result;
        result.real=this->real+right.real;
        result.img=img+right.img;
        return result;
    }
    Complex()
    {
        cout<<"complec default ctor \n";
        this->real=0;
        (*this).img=0;
    }
    Complex(int _real,int _img)
    {
        cout<<"complec 2p ctor \n";
        this->real=_real;
        img=_img;
    }
    Complex(int _num)
    {
        cout<<"complec 1p ctor \n";
        this->real=img=_num;
    }
    //destructor learning purpose //useless
    ~Complex()
    {
        cout<<"complex destructor\n";
    }


    //cpy ctor [useless]
    Complex(const Complex& old)
    {
        real=old.real;
        img=old.img;
    }

    //c1+c2
    Complex operator+(const Complex& right)
    {
        Complex result;
        result.real=real+right.real;
        result.img=img+right.img;
        return result;

        return Complex(real+right.real,img+right.img);
    }

    //c1+10
    Complex operator+(int _num)
    {
        Complex result(this->real+_num,this->img);
        return result;
    }


    //++c1
    Complex operator++()
    {
        this->real++;
        img++;
        return *this;
    }

    //c3=c1++
    Complex operator++(int)
    {
        Complex result(real,img);
        //Complex result(*this);
        this->real++;
        this->img++;
        return result;
    }
    //

    //c1+=c2+=c3
    Complex operator+=(const Complex& right)
    {
        real+=right.real;
        img+=right.img;
        return *this;
    }
    //
    //c1>c2
    int operator>(const Complex& right)
    {
        return real>right.real&& img>right.img;
    }
    //

    //c3=c1=c2    [USELESSSSSSSS]
    Complex& operator=(const Complex& right)
    {
        real=right.real;
        img=right.img;
        return *this;
    }
    //
};


//10+c1
Complex operator+(int _num,Complex right)
{
    return right+ _num;
    Complex result;
    result.SetReal(_num+right.GetReal());
    result.SetImg(right.GetImg());
    return result;
}


Complex AddComplex(Complex left,Complex right)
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
    Complex c1(1,8) , c2(4,7) , c3;
    Complex c4;

    c1.Print() ;
    cout<<"############### \n" ;
    c2.Print() ;
    cout<<"############### \n" ;
    c3.Print() ;
    cout<<"############### \n" ;
   c3 = c1 + c2 ;
   c3.Print() ;
   cout<<"############### \n" ;
   c3 = c1+9;
   c3.Print() ;
   cout<<"############### \n" ;

   c1++;
   c1.Print() ;
   cout<<"############### \n" ;

   c3=++c1;
   c3.Print() ;
cout<<"############### \n" ;


if(c1>c2){
 cout<<"B \n" ;
} else {
cout<<"S \n" ;}

cout<<"############### \n" ;
c4=10+c1;

c4.Print();





    return 0;
}
