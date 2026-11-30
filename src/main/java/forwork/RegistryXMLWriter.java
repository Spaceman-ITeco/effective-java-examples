package forwork;

import java.io.FileOutputStream;
import java.util.*;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.*;
import javax.xml.namespace.QName;
import javax.xml.stream.events.*;

public class RegistryXMLWriter {

    private String configFile;
    public void setFile(String configFile) {
        this.configFile = configFile;
    }
    public void saveConfig() throws Exception {
      // create an XMLOutputFactory
        XMLOutputFactory outputFactory = XMLOutputFactory.newInstance();
        // create XMLEventWriter
        XMLEventWriter eventWriter = outputFactory
                .createXMLEventWriter(new FileOutputStream(configFile), "UTF-8");
        // create an EventFactory
        XMLEventFactory eventFactory = XMLEventFactory.newInstance();
        XMLEvent end = eventFactory.createDTD("\n");
        // create and write Start Tag
        StartDocument startDocument = eventFactory.createStartDocument();
        eventWriter.add(startDocument);
        eventWriter.add(end);
        // create config open tag
        final LinkedHashSet<Attribute> attributes = new LinkedHashSet<>();
        attributes.add(eventFactory.createAttribute(new QName("ДатаФормирования"), "2024-07-10"));
        attributes.add(eventFactory.createAttribute(new QName("НомерДоговора"), "АБ-123456"));
        attributes.add(eventFactory.createAttribute(new QName("ДатаДоговора"), "2024-07-10"));
        attributes.add(eventFactory.createAttribute(new QName("НаименованиеОрганизации"), "ООО УРАЛМАШ НГО ХОЛДИНГ"));
        attributes.add(eventFactory.createAttribute(new QName("ИНН"), "7707727918"));
        attributes.add(eventFactory.createAttribute(new QName("РасчетныйСчетОрганизации"), "40702810392001010601"));
        attributes.add(eventFactory.createAttribute(new QName("БИК"), "044525823"));
        attributes.add(eventFactory.createAttribute(new QName("ИдПервичногоДокумента"), "45b7be4a-d06e-11e4-a860-5404a6efb873"));
        attributes.add(eventFactory.createAttribute(new QName("НомерРеестра"), "1100-000003"));
        attributes.add(eventFactory.createAttribute(new QName("ДатаРеестра"), "2024-07-10+04:00"));
        attributes.add(eventFactory.createAttribute(new QName("xmlns"), "http://v8.1c.ru/edi/edi_stnd/109"));
        StartElement configStartElement = eventFactory.createStartElement(new QName("СчетаПК"),
                attributes.iterator(),null);
        eventWriter.add(configStartElement);
        eventWriter.add(end);
        StartElement openAccounts  = eventFactory.createStartElement("","","ОткрытиеСчетов");
        eventWriter.add(openAccounts);
        eventWriter.add(end);
        final LinkedHashSet<Attribute> employeeAttributes = new LinkedHashSet<>();
        int d = (int) (Math.random() * 3);
        for (int i = 1; i < 2 + d; i++) {
      employeeAttributes.add(eventFactory.createAttribute(new QName("Нпп"), String.valueOf(i)));
      StartElement employee =
          eventFactory.createStartElement(
              new QName("Сотрудник"), employeeAttributes.iterator(), null);
      eventWriter.add(employee);
      eventWriter.add(end);
      createNode(eventWriter, "Фамилия", "Мандрыкина");
      createNode(eventWriter, "Имя", "Мандрыкина");
      createNode(eventWriter, "Отчество", "Мандрыкина");
      createNode(eventWriter, "ОтделениеБанка", "146");
      createNode(eventWriter, "ФилиалОтделенияБанка", "55/0");
      createNode(eventWriter, "ВидВклада", "salary");
      StartElement identificationDoc =
          eventFactory.createStartElement(new QName("УдостоверениеЛичности"), null, null);
      eventWriter.add(identificationDoc);
      eventWriter.add(end);
      createNode(eventWriter, "ВидДокумента", "Паспорт гражданина РФ");
      createNode(eventWriter, "Серия", "09 09");
      createNode(eventWriter, "Номер", "132432");
      createNode(eventWriter, "ДатаВыдачи", "2022-01-01");
      createNode(eventWriter, "КемВыдан", "ПВР №1");
      createNode(eventWriter, "КодПодразделения", "141-196");
      createNode(eventWriter, "КодВидаДокумента", "21");
      EndElement identificationDocEnd =
          eventFactory.createEndElement("", "", "УдостоверениеЛичности");
      eventWriter.add(identificationDocEnd);
      eventWriter.add(end);
      createNode(eventWriter, "ДатаРождения", "1999-03-01");
      createNode(eventWriter, "Пол", "Мужской");
      StartElement workAddress =
          eventFactory.createStartElement(new QName("АдресМестаРаботы"), null, null);
      eventWriter.add(workAddress);
      eventWriter.add(end);
      createNode(eventWriter, "Индекс", "211322");
      StartElement state = eventFactory.createStartElement(new QName("Страна"), null, null);
      eventWriter.add(state);
      eventWriter.add(end);
      createNode(eventWriter, "СтранаНазвание", "Россия");
      createNode(eventWriter, "СтранаСокращение", "РФ");
      createNode(eventWriter, "СтранаКод", "643");
      EndElement stateEnd = eventFactory.createEndElement("", "", "Страна");
      eventWriter.add(stateEnd);
      eventWriter.add(end);
      StartElement region = eventFactory.createStartElement(new QName("Регион"), null, null);
      eventWriter.add(region);
      eventWriter.add(end);
      createNode(eventWriter, "РегионНазвание", "Московская область");
      createNode(eventWriter, "РегионСокращение", "область");
      EndElement regionEnd = eventFactory.createEndElement("", "", "Регион");
      eventWriter.add(regionEnd);
      eventWriter.add(end);
      StartElement district = eventFactory.createStartElement(new QName("Район"), null, null);
      eventWriter.add(district);
      eventWriter.add(end);
      createNode(eventWriter, "РайонНазвание", "Чеховский");
      createNode(eventWriter, "РайонСокращение", "район");
      EndElement districtEnd = eventFactory.createEndElement("", "", "Район");
      eventWriter.add(districtEnd);
      eventWriter.add(end);
      StartElement town = eventFactory.createStartElement(new QName("Город"), null, null);
      eventWriter.add(town);
      eventWriter.add(end);
      createNode(eventWriter, "ГородНазвание", "Чехов");
      createNode(eventWriter, "ГородСокращение", "город");
      EndElement townEnd = eventFactory.createEndElement("", "", "Город");
      eventWriter.add(townEnd);
      eventWriter.add(end);
      StartElement settlement =
          eventFactory.createStartElement(new QName("НаселенныйПункт"), null, null);
      eventWriter.add(settlement);
      eventWriter.add(end);
      createNode(eventWriter, "НаселенныйПунктНазвание", "Дачное");
      createNode(eventWriter, "НаселенныйПунктСокращение", "п");
      EndElement settlementEnd = eventFactory.createEndElement("", "", "НаселенныйПункт");
      eventWriter.add(settlementEnd);
      eventWriter.add(end);
      StartElement street = eventFactory.createStartElement(new QName("Улица"), null, null);
      eventWriter.add(street);
      eventWriter.add(end);
      createNode(eventWriter, "УлицаНазвание", "Лесная");
      createNode(eventWriter, "УлицаСокращение", "ул");
      EndElement streetEnd = eventFactory.createEndElement("", "", "Улица");
      eventWriter.add(streetEnd);
      eventWriter.add(end);
      createNode(eventWriter, "Дом", "1");
      createNode(eventWriter, "Корпус", "А");
      createNode(eventWriter, "Квартира", "144");
      EndElement workAddressEnd = eventFactory.createEndElement("", "", "АдресМестаРаботы");
      eventWriter.add(workAddressEnd);
      eventWriter.add(end);
      createNode(eventWriter, "Должность", "Андеррайтер");

      workAddress = eventFactory.createStartElement(new QName("МестоРождения"), null, null);
      eventWriter.add(workAddress);
      eventWriter.add(end);
      createNode(eventWriter, "Индекс", "211322");
      state = eventFactory.createStartElement(new QName("Страна"), null, null);
      eventWriter.add(state);
      eventWriter.add(end);
      createNode(eventWriter, "СтранаНазвание", "Россия");
      createNode(eventWriter, "СтранаСокращение", "РФ");
      createNode(eventWriter, "СтранаКод", "643");
      stateEnd = eventFactory.createEndElement("", "", "Страна");
      eventWriter.add(stateEnd);
      eventWriter.add(end);
      region = eventFactory.createStartElement(new QName("Регион"), null, null);
      eventWriter.add(region);
      eventWriter.add(end);
      createNode(eventWriter, "РегионНазвание", "Московская область");
      createNode(eventWriter, "РегионСокращение", "область");
      regionEnd = eventFactory.createEndElement("", "", "Регион");
      eventWriter.add(regionEnd);
      eventWriter.add(end);
      district = eventFactory.createStartElement(new QName("Район"), null, null);
      eventWriter.add(district);
      eventWriter.add(end);
      createNode(eventWriter, "РайонНазвание", "Чеховский");
      createNode(eventWriter, "РайонСокращение", "район");
      districtEnd = eventFactory.createEndElement("", "", "Район");
      eventWriter.add(districtEnd);
      eventWriter.add(end);
      town = eventFactory.createStartElement(new QName("Город"), null, null);
      eventWriter.add(town);
      eventWriter.add(end);
      createNode(eventWriter, "ГородНазвание", "Чехов");
      createNode(eventWriter, "ГородСокращение", "город");
      townEnd = eventFactory.createEndElement("", "", "Город");
      eventWriter.add(townEnd);
      eventWriter.add(end);
      settlement = eventFactory.createStartElement(new QName("НаселенныйПункт"), null, null);
      eventWriter.add(settlement);
      eventWriter.add(end);
      createNode(eventWriter, "НаселенныйПунктНазвание", "Дачное");
      createNode(eventWriter, "НаселенныйПунктСокращение", "п");
      settlementEnd = eventFactory.createEndElement("", "", "НаселенныйПункт");
      eventWriter.add(settlementEnd);
      eventWriter.add(end);
      street = eventFactory.createStartElement(new QName("Улица"), null, null);
      eventWriter.add(street);
      eventWriter.add(end);
      createNode(eventWriter, "УлицаНазвание", "Лесная");
      createNode(eventWriter, "УлицаСокращение", "ул");
      streetEnd = eventFactory.createEndElement("", "", "Улица");
      eventWriter.add(streetEnd);
      eventWriter.add(end);
      createNode(eventWriter, "Дом", "1");
      createNode(eventWriter, "Корпус", "А");
      createNode(eventWriter, "Квартира", "144");
      workAddressEnd = eventFactory.createEndElement("", "", "МестоРождения");
      eventWriter.add(workAddressEnd);
      eventWriter.add(end);

      workAddress = eventFactory.createStartElement(new QName("АдресПрописки"), null, null);
      eventWriter.add(workAddress);
      eventWriter.add(end);
      createNode(eventWriter, "Индекс", "211322");
      state = eventFactory.createStartElement(new QName("Страна"), null, null);
      eventWriter.add(state);
      eventWriter.add(end);
      createNode(eventWriter, "СтранаНазвание", "Россия");
      createNode(eventWriter, "СтранаСокращение", "РФ");
      createNode(eventWriter, "СтранаКод", "643");
      stateEnd = eventFactory.createEndElement("", "", "Страна");
      eventWriter.add(stateEnd);
      eventWriter.add(end);
      region = eventFactory.createStartElement(new QName("Регион"), null, null);
      eventWriter.add(region);
      eventWriter.add(end);
      createNode(eventWriter, "РегионНазвание", "Московская область");
      createNode(eventWriter, "РегионСокращение", "область");
      regionEnd = eventFactory.createEndElement("", "", "Регион");
      eventWriter.add(regionEnd);
      eventWriter.add(end);
      district = eventFactory.createStartElement(new QName("Район"), null, null);
      eventWriter.add(district);
      eventWriter.add(end);
      createNode(eventWriter, "РайонНазвание", "Чеховский");
      createNode(eventWriter, "РайонСокращение", "район");
      districtEnd = eventFactory.createEndElement("", "", "Район");
      eventWriter.add(districtEnd);
      eventWriter.add(end);
      town = eventFactory.createStartElement(new QName("Город"), null, null);
      eventWriter.add(town);
      eventWriter.add(end);
      createNode(eventWriter, "ГородНазвание", "Чехов");
      createNode(eventWriter, "ГородСокращение", "город");
      townEnd = eventFactory.createEndElement("", "", "Город");
      eventWriter.add(townEnd);
      eventWriter.add(end);
      settlement = eventFactory.createStartElement(new QName("НаселенныйПункт"), null, null);
      eventWriter.add(settlement);
      eventWriter.add(end);
      createNode(eventWriter, "НаселенныйПунктНазвание", "Дачное");
      createNode(eventWriter, "НаселенныйПунктСокращение", "п");
      settlementEnd = eventFactory.createEndElement("", "", "НаселенныйПункт");
      eventWriter.add(settlementEnd);
      eventWriter.add(end);
      street = eventFactory.createStartElement(new QName("Улица"), null, null);
      eventWriter.add(street);
      eventWriter.add(end);
      createNode(eventWriter, "УлицаНазвание", "Лесная");
      createNode(eventWriter, "УлицаСокращение", "ул");
      streetEnd = eventFactory.createEndElement("", "", "Улица");
      eventWriter.add(streetEnd);
      eventWriter.add(end);
      createNode(eventWriter, "Дом", "1");
      createNode(eventWriter, "Корпус", "А");
      createNode(eventWriter, "Квартира", "144");
      workAddressEnd = eventFactory.createEndElement("", "", "АдресПрописки");
      eventWriter.add(workAddressEnd);
      eventWriter.add(end);

      workAddress = eventFactory.createStartElement(new QName("АдресПроживания"), null, null);
      eventWriter.add(workAddress);
      eventWriter.add(end);
      createNode(eventWriter, "Индекс", "211322");
      state = eventFactory.createStartElement(new QName("Страна"), null, null);
      eventWriter.add(state);
      eventWriter.add(end);
      createNode(eventWriter, "СтранаНазвание", "Россия");
      createNode(eventWriter, "СтранаСокращение", "РФ");
      createNode(eventWriter, "СтранаКод", "643");
      stateEnd = eventFactory.createEndElement("", "", "Страна");
      eventWriter.add(stateEnd);
      eventWriter.add(end);
      region = eventFactory.createStartElement(new QName("Регион"), null, null);
      eventWriter.add(region);
      eventWriter.add(end);
      createNode(eventWriter, "РегионНазвание", "Московская область");
      createNode(eventWriter, "РегионСокращение", "область");
      regionEnd = eventFactory.createEndElement("", "", "Регион");
      eventWriter.add(regionEnd);
      eventWriter.add(end);
      district = eventFactory.createStartElement(new QName("Район"), null, null);
      eventWriter.add(district);
      eventWriter.add(end);
      createNode(eventWriter, "РайонНазвание", "Чеховский");
      createNode(eventWriter, "РайонСокращение", "район");
      districtEnd = eventFactory.createEndElement("", "", "Район");
      eventWriter.add(districtEnd);
      eventWriter.add(end);
      town = eventFactory.createStartElement(new QName("Город"), null, null);
      eventWriter.add(town);
      eventWriter.add(end);
      createNode(eventWriter, "ГородНазвание", "Чехов");
      createNode(eventWriter, "ГородСокращение", "город");
      townEnd = eventFactory.createEndElement("", "", "Город");
      eventWriter.add(townEnd);
      eventWriter.add(end);
      settlement = eventFactory.createStartElement(new QName("НаселенныйПункт"), null, null);
      eventWriter.add(settlement);
      eventWriter.add(end);
      createNode(eventWriter, "НаселенныйПунктНазвание", "Дачное");
      createNode(eventWriter, "НаселенныйПунктСокращение", "п");
      settlementEnd = eventFactory.createEndElement("", "", "НаселенныйПункт");
      eventWriter.add(settlementEnd);
      eventWriter.add(end);
      street = eventFactory.createStartElement(new QName("Улица"), null, null);
      eventWriter.add(street);
      eventWriter.add(end);
      createNode(eventWriter, "УлицаНазвание", "Лесная");
      createNode(eventWriter, "УлицаСокращение", "ул");
      streetEnd = eventFactory.createEndElement("", "", "Улица");
      eventWriter.add(streetEnd);
      eventWriter.add(end);
      createNode(eventWriter, "Дом", "1");
      createNode(eventWriter, "Корпус", "А");
      createNode(eventWriter, "Квартира", "144");
      workAddressEnd = eventFactory.createEndElement("", "", "АдресПроживания");
      eventWriter.add(workAddressEnd);
      eventWriter.add(end);

      createNode(eventWriter, "РабочийТелефон", "9225757534");
      createNode(eventWriter, "ДомашнийТелефон", "9815757534");

      final LinkedHashSet<Attribute> embossingAttributes = new LinkedHashSet<>();
      embossingAttributes.add(eventFactory.createAttribute(new QName("Поле1"), "Smirnov"));
      embossingAttributes.add(eventFactory.createAttribute(new QName("Поле2"), "Anatoliy"));
      embossingAttributes.add(eventFactory.createAttribute(new QName("Поле3"), "Msr"));
      StartElement embossingName =
          eventFactory.createStartElement(
              new QName("ЭмбоссированныйТекст"), embossingAttributes.iterator(), null);
      eventWriter.add(embossingName);
      EndElement embossingNameEnd = eventFactory.createEndElement("", "", "ЭмбоссированныйТекст");
      eventWriter.add(embossingNameEnd);
      eventWriter.add(end);

      createNode(eventWriter, "Сумма", "1000.00000000000000");
      createNode(eventWriter, "КодВалюты", "810");
      createNode(eventWriter, "ПризнакЗарплатный", "1");
      createNode(eventWriter, "Резидент", "true");
      createNode(eventWriter, "Гражданство", "Россия");
      createNode(eventWriter, "КатегорияНаселения", "207");
      createNode(eventWriter, "БонусУчастника", "1");
      createNode(eventWriter, "ТарифСледующийГод", "1000.00000000000000");
      createNode(eventWriter, "ТарифТекущийГод", "1000.00000000000000");
      createNode(eventWriter, "БонусПрограмма", "AE");
      createNode(eventWriter, "ПризнакРассылки", "1");
      createNode(eventWriter, "ИнтернетАдрес", "info@string.rf");
      createNode(eventWriter, "СчетДебета", "40817810749391914282");
      createNode(eventWriter, "МобильныйТелефон", "9185757534");
      createNode(eventWriter, "ОператорСвязи", "918");
      createNode(eventWriter, "МобильныйБанк", "0");
      createNode(eventWriter, "ПередачаБКИ", "false");
      createNode(eventWriter, "КонтрольнаяИнформация", "string");

      EndElement employeeEnd = eventFactory.createEndElement("", "", "Сотрудник");
      eventWriter.add(employeeEnd);
      eventWriter.add(end);
        }
        EndElement openAccountsEnd  = eventFactory.createEndElement("","","ОткрытиеСчетов");
        eventWriter.add(openAccountsEnd);
        eventWriter.add(end);

        StartElement checkSum  = eventFactory.createStartElement("","","КонтрольныеСуммы");
        eventWriter.add(checkSum);
        eventWriter.add(end);
        createNode(eventWriter, "КоличествоЗаписей", String.valueOf(d + 1));
        createNode(eventWriter, "СуммаИтого", String.valueOf(d + 1));
        EndElement checkSumEnd  = eventFactory.createEndElement("","","КонтрольныеСуммы");
        eventWriter.add(checkSumEnd);
        eventWriter.add(end);

        eventWriter.add(eventFactory.createEndElement("", "", "config"));
        eventWriter.add(end);
        eventWriter.add(eventFactory.createEndDocument());
        eventWriter.close();
    }
    private void createNode(XMLEventWriter eventWriter, String name,
                            String value) throws XMLStreamException {
        XMLEventFactory eventFactory = XMLEventFactory.newInstance();
        XMLEvent end = eventFactory.createDTD("\n");
        XMLEvent tab = eventFactory.createDTD("\t");
        // create Start node
        StartElement sElement = eventFactory.createStartElement("", "", name);
        eventWriter.add(tab);
        eventWriter.add(sElement);
        // create Content
        Characters characters = eventFactory.createCharacters(value);
        eventWriter.add(characters);
        // create End node
        EndElement eElement = eventFactory.createEndElement("", "", name);
        eventWriter.add(eElement);
        eventWriter.add(end);
    }

}
