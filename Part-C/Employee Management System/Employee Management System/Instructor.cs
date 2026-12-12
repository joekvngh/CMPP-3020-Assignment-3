using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class Instructor : FullTimeEmployee
	{
		public string CourseLoad { get; set; }

		public Instructor(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			double annualSalary,
			string courseLoad,
			Manager? manager = null)
			: base(firstName, lastName, dateOfBirth, id, position, DepartmentType.Staff, annualSalary, manager)
		{
			if (string.IsNullOrWhiteSpace(courseLoad))
				throw new InvalidDataException("Course load cannot be empty.");
			CourseLoad = courseLoad.Trim();
		}

		public override string ReportToManager()
		{
			string managerName = Manager != null ? Manager.FullName : "Academic Chair";
			return $"[Dynamic Binding - Instructor] {FullName} ({Position}, {CourseLoad}) reports academic progress to {managerName}.";
		}

		public override string ToFileRecord()
		{
			return $"{base.ToFileRecord()}|Courses:{CourseLoad}";
		}
	}
}
