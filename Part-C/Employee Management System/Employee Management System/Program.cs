using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	internal class Program
	{
		static void Main(string[] args)
		{
			Console.WriteLine("=== SAIT Employee Management System (C#) ===");

			try
			{
				var deptChair = new Manager(
					"Elena", "Rostova", new DateTime(1982, 4, 15),
					"M001", "Academic Chair", DepartmentType.Staff, 115000);

				var payrollLead = new Manager(
					"Marcus", "Chen", new DateTime(1985, 9, 2),
					"M002", "Payroll Manager", DepartmentType.Payroll, 98000, deptChair);

				var seniorInst = new Instructor(
					"David", "Patel", new DateTime(1979, 11, 20),
					"E101", "Senior Instructor", 88000, "CMPP-3020, CPRG-211");

				var adjunctInst = new PartTimeEmployee(
					"Sarah", "Jenkins", new DateTime(1992, 6, 8),
					"E102", "Adjunct Instructor", DepartmentType.Staff, 65.00, 24.0);

				var payrollSpec = new PayrollEmployee(
					"Priya", "Nair", new DateTime(1990, 2, 14),
					"E103", "Payroll Specialist", 72000);

				deptChair.AddDirectReport(seniorInst);
				deptChair.AddDirectReport(adjunctInst);
				payrollLead.AddDirectReport(payrollSpec);

				var employees = new List<Employee>
				{
					deptChair, payrollLead, seniorInst, adjunctInst, payrollSpec
				};

				Console.WriteLine("\n--- Employees & Static Binding (GetPaid) ---");
				foreach (var emp in employees)
				{
					Console.WriteLine(emp.ToString());
				}
				Console.WriteLine($"Senior Instructor with $500 bonus: ${seniorInst.GetPaid(500.0):F2}");
				Console.WriteLine($"Adjunct Instructor with 4 OT hrs @ 1.5x: ${adjunctInst.GetPaid(4.0, 1.5):F2}");

				Console.WriteLine("\n--- Dynamic Binding (ReportToManager) ---");
				foreach (var emp in employees)
				{
					Console.WriteLine(emp.ReportToManager());
				}

				// Exception test cases
				Console.WriteLine("\n--- Exception Handling Tests ---");
				try
				{
					var invalidEmp = new PartTimeEmployee(
						"", "Smith", new DateTime(1995, 1, 1),
						"E999", "Adjunct Instructor", DepartmentType.Staff, 50.0, 10.0);
				}
				catch (InvalidDataException ex)
				{
					Console.WriteLine($"Caught InvalidDataException: {ex.Message}");
				}

				try
				{
					_ = seniorInst.GetPaid(-100.0);
				}
				catch (InvalidDataException ex)
				{
					Console.WriteLine($"Caught InvalidDataException: {ex.Message}");
				}

				// Parallel file I/O while another thread runs
				Console.WriteLine("\n--- Parallel File Persistence ---");
				string filePath = "employees_data.txt";
				var fileWorker = new EmployeeFileWorker(filePath, employees);

				Thread writerThread = new Thread(fileWorker.WriteEmployeesToFile);
				Thread readerThread = new Thread(() =>
				{
					writerThread.Join();
					fileWorker.ReadEmployeesFromFile();
				});
				Thread sideTaskThread = new Thread(() =>
				{
					for (int i = 1; i <= 3; i++)
					{
						Console.WriteLine($"[Background Thread {Thread.CurrentThread.ManagedThreadId}] Heartbeat {i} while I/O runs...");
						Thread.Sleep(50);
					}
				});

				writerThread.Start();
				readerThread.Start();
				sideTaskThread.Start();

				writerThread.Join();
				readerThread.Join();
				sideTaskThread.Join();
			}
			catch (Exception ex)
			{
				Console.WriteLine($"Unexpected error: {ex.Message}");
			}

			Console.WriteLine("=== Done ===");
		}
	}
}
