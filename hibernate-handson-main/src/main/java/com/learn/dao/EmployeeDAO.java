package com.learn.dao;

import com.learn.config.HibernateUtil;
import com.learn.entity.Employee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeeDAO {

    private SessionFactory factory = HibernateUtil.getSessionFactory();

    public void addEmployee(Employee employee) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            session.persist(employee);
            tx.commit();
            System.out.println("Employee Added Successfully");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Employee getEmployee(int employeeId) {
        try (Session session = factory.openSession()) {
            return session.get(Employee.class, employeeId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> getAllEmployee() {
        try (Session session = factory.openSession()) {
            Query<Employee> query = session.createQuery("from Employee", Employee.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateEmployeeSalary(int employeeId, double salary) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, employeeId);
            if (employee != null) {
                employee.setSalary(salary);
                session.merge(employee);
                tx.commit();
                System.out.println("Employee Salary Updated Successfully");
            } else {
                System.out.println("Employee not found with ID: " + employeeId);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int employeeId) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, employeeId);
            if (employee != null) {
                session.remove(employee);
                tx.commit();
                System.out.println("Employee Deleted Successfully");
            } else {
                System.out.println("Employee not found with ID: " + employeeId);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        try (Session session = factory.openSession()) {
            Query<Employee> query = session.createQuery(
                "from Employee where department = :dept", Employee.class);
            query.setParameter("dept", department);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> getEmployeesPaginated(int pageNumber, int pageSize) {
        try (Session session = factory.openSession()) {
            Query<Employee> query = session.createQuery("from Employee", Employee.class);
            query.setFirstResult((pageNumber - 1) * pageSize);
            query.setMaxResults(pageSize);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> searchEmployees(String department, Double minSalary, Double maxSalary) {
        try (Session session = factory.openSession()) {
            StringBuilder hql = new StringBuilder("from Employee where 1=1");
            if (department != null && !department.isEmpty()) {
                hql.append(" and department = :dept");
            }
            if (minSalary != null) {
                hql.append(" and salary >= :minSal");
            }
            if (maxSalary != null) {
                hql.append(" and salary <= :maxSal");
            }
            Query<Employee> query = session.createQuery(hql.toString(), Employee.class);
            if (department != null && !department.isEmpty()) {
                query.setParameter("dept", department);
            }
            if (minSalary != null) {
                query.setParameter("minSal", minSalary);
            }
            if (maxSalary != null) {
                query.setParameter("maxSal", maxSalary);
            }
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
