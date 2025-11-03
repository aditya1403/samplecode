
package com.company.app.mainetl.service.impl;

import com.company.app.mainetl.business.context.MainetlContext;
import com.company.app.mainetl.business.model.MainetlConstant;
import com.company.app.mainetl.service.MainetlProcess;
import com.netfective.bluage.gapwalk.datasimplifier.utils.DataUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.NumberUtils;
import com.netfective.bluage.gapwalk.datasimplifier.utils.StringUtils;
import com.netfective.bluage.gapwalk.rt.call.ExecutionController;
import com.netfective.bluage.gapwalk.rt.io.OpenMode;
import com.netfective.bluage.gapwalk.rt.io.SequentialFile;
import com.netfective.bluage.gapwalk.runtime.statements.CallBuilder;
import com.netfective.bluage.gapwalk.runtime.statements.StringConcatenationBuilder;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Class MainetlProcessImpl
 * 
 * Defines application services for MainetlProcess
 * @see MainetlProcess
 */
@Service("com.company.app.mainetl.service.MainetlProcess")
@Lazy

public class MainetlProcessImpl implements MainetlProcess {

	/**
	 * The logger.
	 */
	private static final Logger LOGGER = LoggerFactory.getLogger(MainetlProcessImpl.class);


	/**
	 * Process operation begin.
	 * 
	 * PROGRAM-ID.MAINETL.
	 * 
	 * @param ctx 
	 * @param ctrl 
	 */
	@Override
	public void begin(final MainetlContext ctx, final ExecutionController ctrl) {
		boolean eof = false; 
		SequentialFile infile = ctx.getInfileHandler(ctrl.getExecutionContext()); 
		SequentialFile outfile = ctx.getOutfileHandler(ctrl.getExecutionContext()); 
		infile.open(OpenMode.INPUT);
		outfile.open(OpenMode.OUTPUT);
		while (DataUtils.compare(ctx.getEof().getEofReference(), "Y") != 0) {
			infile.read();
			eof = infile.isAtEnd();
			if (eof) {
				ctx.getEof().setEof("Y");
			} else {
				if (DataUtils.compare(ctx.getInfile().getEmpDeptReference(), "HR") == 0 || DataUtils.compare(ctx.getInfile().getEmpDeptReference(), "FIN") == 0 || DataUtils.compare(ctx.getInfile().getEmpDeptReference(), "ENG") == 0) {
					if (DataUtils.compare(ctx.getInfile().getEmpGradeReference(), "A") == 0) {
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(new BigDecimal(ctx.getInfile().getEmpSalary()).multiply(MainetlConstant.CONST_1).intValue());
					} else if (DataUtils.compare(ctx.getInfile().getEmpGradeReference(), "B") == 0) {
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(new BigDecimal(ctx.getInfile().getEmpSalary()).multiply(MainetlConstant.CONST_11).intValue());
					} else if (DataUtils.compare(ctx.getInfile().getEmpGradeReference(), "C") == 0) {
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(new BigDecimal(ctx.getInfile().getEmpSalary()).multiply(MainetlConstant.CONST_12).intValue());
					} else {
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(ctx.getInfile().getEmpSalary());
					}
					if (NumberUtils.gt(ctx.getWsUpdatedSalary().getWsUpdatedSalaryReference(), 60000)) {
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(ctx.getWsUpdatedSalary().getWsUpdatedSalary() + 5000);
					} 
					if (NumberUtils.gt(ctx.getWsUpdatedSalary().getWsUpdatedSalaryReference(), 70000)) {
						ctx.getWsTax().setWsTax(new BigDecimal(ctx.getWsUpdatedSalary().getWsUpdatedSalary()).multiply(MainetlConstant.CONST_0).intValue());
						ctx.getWsUpdatedSalary().setWsUpdatedSalary(ctx.getWsUpdatedSalary().getWsUpdatedSalary() - ctx.getWsTax().getWsTax());
					} 
					if (NumberUtils.gt(ctx.getWsUpdatedSalary().getWsUpdatedSalaryReference(), 75000)) {
						ctx.getWsFlag().setWsFlag("HIGH");
					} else {
						ctx.getWsFlag().setWsFlag("NORMAL");
					}
					ctx.getWsCallParam().setWsCallParam(ctx.getWsUpdatedSalary().getWsUpdatedSalary());
					ctrl.callSubProgram("CALCBENEFIT", CallBuilder.newInstance()
						.byReference(ctx.getWsCallParam().getWsCallParamReference())
						.byReference(ctx.getWsCallResult().getWsCallResultReference())
						.getArguments(), ctx);
					ctx.getWsUpdatedSalary().setWsUpdatedSalary(ctx.getWsUpdatedSalary().getWsUpdatedSalary() + ctx.getWsCallResult().getWsCallResult());
					StringConcatenationBuilder.newInstance(ctx.getWsText().getWsTextReference())
						.addDelimitedBySize(ctx.getInfile().getEmpIdReference().getValue(String.class))
						.addDelimitedBySize("|")
						.addDelimitedBySize(StringUtils.upperCase(ctx.getInfile().getEmpName()))
						.addDelimitedBySize("|")
						.addDelimitedBySize(ctx.getWsUpdatedSalary().getWsUpdatedSalaryReference().getValue(String.class))
						.addDelimitedBySize("|")
						.addDelimitedBySize(ctx.getWsFlag().getWsFlagReference().getBytes())
						.end();
					ctx.getOutfile().getOutRecordReference().setValue(ctx.getWsText().getWsTextReference());
					outfile.write(ctx.getOutfile().getOutRecordReference());
				} 
			}
		}
		infile.close();
		outfile.close();
		ctrl.stopRunUnit();
	}

}
