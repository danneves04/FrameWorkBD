/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tpsemana11;

import java.lang.reflect.*;

/**
 *
 * @author MauricioAsenjo
 */
public class MyDAL {

public static void geraTabela(Object obj)
{
Field[] f  = obj.getClass().getDeclaredFields();
String sql = "Create Table Tab" + obj.getClass().getSimpleName() + " (";
//Create Table tabLivro (titulo varchar(60), autor varchar(60), anoLancamento varchar(60) )


for(int i=0; i<f.length; ++i)
{
    sql += f[i].getName() + " " + (f[i].getType().getSimpleName().equals("String")?"varchar(60)":f[i].getType());
    if (i!=(f.length-1)) sql = sql + ", ";
}
sql += ")";
System.out.println(sql);
}

public static void set(Object obj)
{
Field[] f  = obj.getClass().getDeclaredFields();
String sql = "Insert Into Tab" + obj.getClass().getSimpleName() + " (";



System.out.println(sql);
}

}
