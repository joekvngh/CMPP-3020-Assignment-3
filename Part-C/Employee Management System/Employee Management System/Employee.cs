using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public enum DepartmentType
	{
		Payroll,
		Staff,
		Administration,
		IT
	}
	public abstract class Employee
	{
		private string _firstName = string.Empty;
		private string _lastName = string.Empty;
		private DateTime _dateOfBirth;
		private string _id = string.Empty;
		private string _position = string.Empty;
		private DepartmentType _department;
		private Manager? _manager;

		protected Employee(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			DepartmentType department,
			Manager? manager = null)
		{
			FirstName = firstName;
			LastName = lastName;
			DateOfBirth = dateOfBirth;
			Id = id;
			Position = position;
			Department = department;
			Manager = manager;
		}

		public string FirstName
		{
			get => _firstName;
			set
			{
				if (string.IsNullOrWhiteSpace(value))
					throw new InvalidDataException("First name cannot be empty.");
				_firstName = value.Trim();
			}
		}

		public string LastName
		{
			get => _lastName;
			set
			{
				if (string.IsNullOrWhiteSpace(value))
					throw new InvalidDataException("Last name cannot be empty.");
				_lastName = value.Trim();
			}
		}

		public DateTime DateOfBirth
		{
			get => _dateOfBirth;
			set
			{
				if (value >= DateTime.Today.AddYears(-16))
					throw new InvalidDataException("Employee must be at least 16 years old.");
				_dateOfBirth = value;
			}
		}

		public string Id
		{
			get => _id;
			set
			{
				if (string.IsNullOrWhiteSpace(value))
					throw new InvalidDataException("Employee ID cannot be empty.");
				_id = value.Trim();
			}
		}

		public string Position
		{
			get => _position;
			set
			{
				if (string.IsNullOrWhiteSpace(value))
					throw new InvalidDataException("Position cannot be empty.");
				_position = value.Trim();
			}
		}

		public DepartmentType Department
		{
			get => _department;
			set => _department = value;
		}

		public Manager? Manager
		{
			get => _manager;
			set => _manager = value;
		}

		public string FullName => $"{FirstName} {LastName}";

		// Dynamic binding: overridden in subclasses
		public virtual string ReportToManager()
		{
			string managerName = Manager != null ? Manager.FullName : "No Manager Assigned";
			return $"[Dynamic Binding] {FullName} ({Position}, {Department}) reports to {managerName}.";
		}

		// Static binding (method overloading): base pay and pay with bonus/stipend
		public abstract double GetPaid();

		public virtual double GetPaid(double bonus)
		{
			if (bonus < 0)
				throw new InvalidDataException("Bonus cannot be negative.");
			return GetPaid() + bonus;
		}

		public virtual string ToFileRecord()
		{
			string typeName = GetType().Name;
			string mgrId = Manager != null ? Manager.Id : "NONE";
			return $"{typeName}|{Id}|{FirstName}|{LastName}|{DateOfBirth:yyyy-MM-dd}|{Department}|{Position}|{mgrId}";
		}

		public override string ToString()
		{
			return $"{Id} - {FullName} | {Department} | {Position} | Base Pay: ${GetPaid():F2}";
		}
	}


}
