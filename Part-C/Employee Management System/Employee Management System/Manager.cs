using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class Manager : FullTimeEmployee
	{
		private readonly List<Employee> _directReports = new List<Employee>();

		public Manager(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			DepartmentType department,
			double annualSalary,
			Manager? upperManager = null)
			: base(firstName, lastName, dateOfBirth, id, position, department, annualSalary, upperManager)
		{
		}

		public IReadOnlyList<Employee> DirectReports => _directReports.AsReadOnly();

		public void AddDirectReport(Employee employee)
		{
			if (employee == null)
				throw new InvalidDataException("Cannot assign a null employee to a manager.");
			if (ReferenceEquals(this, employee))
				throw new InvalidDataException("An employee cannot manage themselves.");

			employee.Manager = this;
			if (!_directReports.Contains(employee))
			{
				_directReports.Add(employee);
			}
		}

		public override string ReportToManager()
		{
			string mgr = Manager != null ? Manager.FullName : "VP / Dean";
			return $"[Dynamic Binding - Manager] {FullName} ({Position}, {_directReports.Count} direct reports) reports to {mgr}.";
		}
	}
}
