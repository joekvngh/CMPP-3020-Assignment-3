using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class PartTimeEmployee : Employee
	{
		private double _hourlyRate;
		private double _hoursWorked;

		public PartTimeEmployee(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			DepartmentType department,
			double hourlyRate,
			double hoursWorked,
			Manager? manager = null)
			: base(firstName, lastName, dateOfBirth, id, position, department, manager)
		{
			HourlyRate = hourlyRate;
			HoursWorked = hoursWorked;
		}

		public double HourlyRate
		{
			get => _hourlyRate;
			set
			{
				if (value <= 0)
					throw new InvalidDataException("Hourly rate must be greater than zero.");
				_hourlyRate = value;
			}
		}

		public double HoursWorked
		{
			get => _hoursWorked;
			set
			{
				if (value < 0)
					throw new InvalidDataException("Hours worked cannot be negative.");
				_hoursWorked = value;
			}
		}

		public override double GetPaid()
		{
			return Math.Round(HourlyRate * HoursWorked, 2);
		}

		// Static binding overload: pay with extra hours
		public double GetPaid(double extraHours, double overtimeMultiplier)
		{
			if (extraHours < 0 || overtimeMultiplier <= 0)
				throw new InvalidDataException("Extra hours must be non-negative and multiplier must be positive.");
			double overtimePay = extraHours * HourlyRate * overtimeMultiplier;
			return Math.Round(GetPaid() + overtimePay, 2);
		}

		public override string ReportToManager()
		{
			string managerName = Manager != null ? Manager.FullName : "Department Lead";
			return $"[Dynamic Binding - Part-Time] {FullName} ({Position}) logs timesheet with {managerName}.";
		}

		public override string ToFileRecord()
		{
			return $"{base.ToFileRecord()}|Rate:{HourlyRate:F2}|Hours:{HoursWorked:F2}";
		}
	}
}
