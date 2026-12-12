using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class FullTimeEmployee : Employee
	{
		private double _annualSalary;

		public FullTimeEmployee(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			DepartmentType department,
			double annualSalary,
			Manager? manager = null)
			: base(firstName, lastName, dateOfBirth, id, position, department, manager)
		{
			AnnualSalary = annualSalary;
		}

		public double AnnualSalary
		{
			get => _annualSalary;
			set
			{
				if (value <= 0)
					throw new InvalidDataException("Annual salary must be greater than zero.");
				_annualSalary = value;
			}
		}

		// Bi-weekly pay calculation
		public override double GetPaid()
		{
			return Math.Round(AnnualSalary / 26.0, 2);
		}

		// Static binding overload: bi-weekly pay + bonus
		public override double GetPaid(double bonus)
		{
			if (bonus < 0)
				throw new InvalidDataException("Bonus cannot be negative.");
			return Math.Round(GetPaid() + bonus, 2);
		}

		public override string ReportToManager()
		{
			string managerName = Manager != null ? Manager.FullName : "Executive Lead";
			return $"[Dynamic Binding - Full-Time] {FullName} ({Position}) submits weekly status to {managerName}.";
		}

		public override string ToFileRecord()
		{
			return $"{base.ToFileRecord()}|Salary:{AnnualSalary:F2}";
		}
	}
}
