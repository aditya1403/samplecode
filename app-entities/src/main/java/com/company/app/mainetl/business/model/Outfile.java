package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.AlphanumericType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Data simplifier file Outfile.
 * 
 * <p>About 'outRecord' field, <br>uml entity: com.company.app.mainetl.business.model.OutRecord
 * <br></p>
 * 
 */
@Component("com.company.app.mainetl.business.model.Outfile")
@Lazy
@Scope("prototype")
public class Outfile extends RecordEntity {

	private final Group root = new Group(getData());
	private final Elementary outRecord = new Elementary(root,new AlphanumericType(100));
	 
	/**
	 * Instantiate a new Outfile.
	 * @param configuration the configuration
	 */
	public Outfile(@Qualifier("MainetlContextConfiguration") Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}
 
	/**
	 * Gets the reference for attribute outRecord.
	 * @return the outRecord attribute reference
	 */
	public ElementaryRangeReference getOutRecordReference() {
		return outRecord.getReference();
	}

	/**
	 * Getter for outRecord attribute.
	 * @return outRecord attribute
	 */
	public String getOutRecord() {
		return outRecord.getValue();
	}

	/**
	 * Setter for outRecord attribute.
	 * @param outRecord the new value of outRecord
	 */
	public void setOutRecord(String outRecord) {
		this.outRecord.setValue(outRecord);
	}
}
