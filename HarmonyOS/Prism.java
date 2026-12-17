import java.awt.image.*;import javax.imageio.*;import java.io.*;
class Prism{
static double bell(double t){return Math.exp(-t*t);}
static int c(double t){return (int)Math.min(255,Math.max(0,t));}
public static void main(String[] args)throws Exception{
int w=1440,h=3200; var b=new BufferedImage(w,h,1);var rng=new java.util.Random(1);
for(int j=0;j<h;j++)for(int i=0;i<w;i++){
double x=i/(double)w,y=j/(double)h,d=y+.43*x-.797+.042*Math.sin(4*x),e=y-.18+.32*x*x;
double a=bell((d+.12)/.19),k=bell((d+.044)/.064),l=bell(d/.003)+.58*bell((d+.007)/.011),r=bell((d-.016)/.009),s=bell((d-.31)/.22),t=bell(e/.19),q=bell((e-.03)/.035),f=.46+.54*x,n=rng.nextGaussian()*1.1;
double z=(k*104+l*152+r*44)*f+n;
b.setRGB(i,j,c(21+39*a+z+43*s+28*t+17*q+39*l)<<16|c(24+65*a+z+49*s+42*t+24*q+15*l)<<8|c(92+112*a+z*.65+98*s+119*t+31*q));}
ImageIO.write(b,"png",new File("theme/backgrounds/Prism.png"));}}
