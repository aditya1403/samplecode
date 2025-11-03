package com.company.app.calcbenefit.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity InSalary.
 * 
 * <p>About 'inSalary' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class InSalary extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary inSalary = new Elementary(root,new ZonedType(5, 0, false));
	
	/**
	 * Instantiate a new InSalary with a default record.
	 * @param configuration the configuration
	 */
	public InSalary(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new InSalary bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public InSalary(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute inSalary.
	 * @return the inSalary attribute reference
	 */
	public ElementaryRangeReference getInSalaryReference() {
		return inSalary.getReference();
	}

	/**
	 * Getter for inSalary attribute.
	 * @return inSalary attribute
	 */
	public int getInSalary() {
		return inSalary.getValue();
	}

	/**
	 * Setter for inSalary attribute.
	 * @param inSalary the new value of inSalary
	 */
	public void setInSalary(int inSalary) {
		this.inSalary.setValue(inSalary);
	}
}
