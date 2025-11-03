package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Filler;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file Infile.
 * 
 * <p>About 'inRecord' field, <br>uml entity: com.company.app.mainetl.business.model.InRecord
 * <br></p>
 * 
 */
@Component("com.company.app.mainetl.business.model.Infile")
@Lazy
@Scope("prototype")
public class Infile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Group inRecord = new Group(root);
	private final Elementary empId = new Elementary(inRecord,new ZonedType(4, 0, false));
	@SuppressWarnings("unused")
	private final Filler filler = new Filler(inRecord,new AlphanumericType(1),"|");
	private final Elementary empName = new Elementary(inRecord,new AlphanumericType(20));
	@SuppressWarnings("unused")
	private final Filler filler1 = new Filler(inRecord,new AlphanumericType(1),"|");
	private final Elementary empSalary = new Elementary(inRecord,new ZonedType(5, 0, false));
	@SuppressWarnings("unused")
	private final Filler filler2 = new Filler(inRecord,new AlphanumericType(1),"|");
	private final Elementary empGrade = new Elementary(inRecord,new AlphanumericType(1));
	@SuppressWarnings("unused")
	private final Filler filler3 = new Filler(inRecord,new AlphanumericType(1),"|");
	private final Elementary empDept = new Elementary(inRecord,new AlphanumericType(5));
	 
	/**
	 * Instantiate a new Infile.
	 * @param configuration the configuration
	 */
	public Infile(@Qualifier("MainetlContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
	
	/**
	 * Gets the reference for attribute inRecord.
	 * @return the inRecord attribute reference
	 */
	public RangeReference getInRecordReference() {
		return inRecord.getReference();
	}	
				
	/**
	 * Setter for inRecord .
	 */
   	public void setInRecord(RangeReference reference) {
       	inRecord.getReference().setBytes(reference.getBytes());
   	}
 
	/**
	 * Gets the reference for attribute empId.
	 * @return the empId attribute reference
	 */
	public ElementaryRangeReference getEmpIdReference() {
		return empId.getReference();
	}

	/**
	 * Getter for empId attribute.
	 * @return empId attribute
	 */
	public int getEmpId() {
		return empId.getValue();
	}

	/**
	 * Setter for empId attribute.
	 * @param empId the new value of empId
	 */
	public void setEmpId(int empId) {
		this.empId.setValue(empId);
	}
	/**
	 * Gets the reference for attribute empName.
	 * @return the empName attribute reference
	 */
	public ElementaryRangeReference getEmpNameReference() {
		return empName.getReference();
	}

	/**
	 * Getter for empName attribute.
	 * @return empName attribute
	 */
	public String getEmpName() {
		return empName.getValue();
	}

	/**
	 * Setter for empName attribute.
	 * @param empName the new value of empName
	 */
	public void setEmpName(String empName) {
		this.empName.setValue(empName);
	}
	/**
	 * Gets the reference for attribute empSalary.
	 * @return the empSalary attribute reference
	 */
	public ElementaryRangeReference getEmpSalaryReference() {
		return empSalary.getReference();
	}

	/**
	 * Getter for empSalary attribute.
	 * @return empSalary attribute
	 */
	public int getEmpSalary() {
		return empSalary.getValue();
	}

	/**
	 * Setter for empSalary attribute.
	 * @param empSalary the new value of empSalary
	 */
	public void setEmpSalary(int empSalary) {
		this.empSalary.setValue(empSalary);
	}
	/**
	 * Gets the reference for attribute empGrade.
	 * @return the empGrade attribute reference
	 */
	public ElementaryRangeReference getEmpGradeReference() {
		return empGrade.getReference();
	}

	/**
	 * Getter for empGrade attribute.
	 * @return empGrade attribute
	 */
	public String getEmpGrade() {
		return empGrade.getValue();
	}

	/**
	 * Setter for empGrade attribute.
	 * @param empGrade the new value of empGrade
	 */
	public void setEmpGrade(String empGrade) {
		this.empGrade.setValue(empGrade);
	}
	/**
	 * Gets the reference for attribute empDept.
	 * @return the empDept attribute reference
	 */
	public ElementaryRangeReference getEmpDeptReference() {
		return empDept.getReference();
	}

	/**
	 * Getter for empDept attribute.
	 * @return empDept attribute
	 */
	public String getEmpDept() {
		return empDept.getValue();
	}

	/**
	 * Setter for empDept attribute.
	 * @param empDept the new value of empDept
	 */
	public void setEmpDept(String empDept) {
		this.empDept.setValue(empDept);
	}
}
