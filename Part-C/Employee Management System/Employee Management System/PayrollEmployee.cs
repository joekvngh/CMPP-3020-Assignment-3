using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Employee_Management_System
{
	public class PayrollEmployee : FullTimeEmployee
	{
		public PayrollEmployee(
			string firstName,
			string lastName,
			DateTime dateOfBirth,
			string id,
			string position,
			double annualSalary,
			Manager? manager = null)
			: base(firstName, lastName, dateOfBirth, id, position, DepartmentType.Payroll, annualSalary, manager)
		{
		}

		public override string ReportToManager()
		{
			string managerName = Manager != null ? Manager.FullName : "Payroll Director";
			return $"[Dynamic Binding - Payroll] {FullName} ({Position}) reconciles pay run under {managerName}.";
		}
	}
}
