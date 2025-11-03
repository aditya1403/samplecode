package com.company.app.calcbenefit.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity OutBenefit.
 * 
 * <p>About 'outBenefit' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class OutBenefit extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary outBenefit = new Elementary(root,new ZonedType(5, 0, false));
	
	/**
	 * Instantiate a new OutBenefit with a default record.
	 * @param configuration the configuration
	 */
	public OutBenefit(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new OutBenefit bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public OutBenefit(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute outBenefit.
	 * @return the outBenefit attribute reference
	 */
	public ElementaryRangeReference getOutBenefitReference() {
		return outBenefit.getReference();
	}

	/**
	 * Getter for outBenefit attribute.
	 * @return outBenefit attribute
	 */
	public int getOutBenefit() {
		return outBenefit.getValue();
	}

	/**
	 * Setter for outBenefit attribute.
	 * @param outBenefit the new value of outBenefit
	 */
	public void setOutBenefit(int outBenefit) {
		this.outBenefit.setValue(outBenefit);
	}
}
