package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
 public static void main(String[] args) 
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  // INSERT
  Transaction t = session.beginTransaction();

  Library lib = new Library();
  lib.setName("Java Programming");
  lib.setDescription("Java Book");
  lib.setDate("2026");
  lib.setStatus("Available");

  session.save(lib);

  t.commit();
  System.out.println("Record Inserted");

  // DELETE
  Transaction t2 = session.beginTransaction();

  Library l = session.get(Library.class, 1);

  if(l != null)
  {
   session.delete(l);
   System.out.println("Record Deleted");
  }

  t2.commit();

  session.close();
  sf.close();
 }
}