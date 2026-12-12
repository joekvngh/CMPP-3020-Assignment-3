using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class EmployeeFileWorker
	{
		private static readonly object FileLock = new object();
		private readonly string _filePath;
		private readonly IEnumerable<Employee> _employees;

		public EmployeeFileWorker(string filePath, IEnumerable<Employee> employees)
		{
			if (string.IsNullOrWhiteSpace(filePath))
				throw new InvalidDataException("File path cannot be empty.");
			_filePath = filePath;
			_employees = employees ?? throw new InvalidDataException("Employee list cannot be null.");
		}

		public void WriteEmployeesToFile()
		{
			try
			{
				lock (FileLock)
				{
					var lines = new List<string>();
					foreach (var emp in _employees)
					{
						lines.Add(emp.ToFileRecord());
					}
					File.WriteAllLines(_filePath, lines);
					Console.WriteLine($"[Thread {Thread.CurrentThread.ManagedThreadId}] Wrote {lines.Count} employee records to '{_filePath}'.");
				}
			}
			catch (IOException ex)
			{
				Console.WriteLine($"[File Error] Failed writing to '{_filePath}': {ex.Message}");
			}
		}

		public void ReadEmployeesFromFile()
		{
			try
			{
				lock (FileLock)
				{
					if (!File.Exists(_filePath))
					{
						Console.WriteLine($"[File Warning] '{_filePath}' does not exist yet.");
						return;
					}

					string[] lines = File.ReadAllLines(_filePath);
					Console.WriteLine($"[Thread {Thread.CurrentThread.ManagedThreadId}] Read {lines.Length} lines from '{_filePath}':");
					foreach (string line in lines)
					{
						Console.WriteLine($"  -> {line}");
					}
				}
			}
			catch (IOException ex)
			{
				Console.WriteLine($"[File Error] Failed reading from '{_filePath}': {ex.Message}");
			}
		}
	}
}
